<template>
  <div class="app-container dashboard-container">
    <el-row :gutter="16" class="panel-group">
      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="hover" class="panel-card income">
          <div class="panel-title">今日收入</div>
          <div class="panel-value">¥ {{ formatAmount(panelData.todayIncome) }}</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="hover" class="panel-card device">
          <div class="panel-title">总设备数</div>
          <div class="panel-value">{{ panelData.totalDevices }}</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="hover" class="panel-card power">
          <div class="panel-title">今日充电量</div>
          <div class="panel-value">{{ formatAmount(panelData.todayPower) }} kWh</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="hover" class="panel-card member">
          <div class="panel-title">累计会员数</div>
          <div class="panel-value">{{ panelData.totalMembers }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16" class="chart-row">
      <el-col :xs="24" :lg="16">
        <el-card shadow="never" class="chart-card">
          <div slot="header" class="card-header">最近7天收入趋势</div>
          <div ref="incomeTrendChart" class="chart-box"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="8">
        <el-card shadow="never" class="chart-card">
          <div slot="header" class="card-header">设备状态分布</div>
          <div ref="statusPieChart" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from "echarts"
import { getStatistics, listOrder } from "@/api/business/order"
import { getStatusCount, listDevice } from "@/api/business/device"
import { listMember } from "@/api/business/member"

export default {
  name: "Index",
  data() {
    return {
      panelData: {
        todayIncome: 0,
        totalDevices: 0,
        todayPower: 0,
        totalMembers: 0
      },
      incomeTrendData: {
        dates: [],
        values: []
      },
      statusData: [],
      incomeTrendChart: null,
      statusPieChart: null
    }
  },
  mounted() {
    this.initDashboard()
    window.addEventListener("resize", this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener("resize", this.handleResize)
    if (this.incomeTrendChart) {
      this.incomeTrendChart.dispose()
      this.incomeTrendChart = null
    }
    if (this.statusPieChart) {
      this.statusPieChart.dispose()
      this.statusPieChart = null
    }
  },
  methods: {
    async initDashboard() {
      await Promise.all([
        this.loadIncomeStatistics(),
        this.loadStatusCount(),
        this.loadPanelSummary()
      ])
      this.$nextTick(() => {
        this.initIncomeTrendChart()
        this.initStatusPieChart()
      })
    },
    async loadIncomeStatistics() {
      try {
        const res = await getStatistics()
        const data = Array.isArray(res.data) ? res.data : []
        this.incomeTrendData.dates = data.map(item => item.date || "")
        this.incomeTrendData.values = data.map(item => Number(item.income || 0))
        this.panelData.todayIncome = this.incomeTrendData.values.length
          ? this.incomeTrendData.values[this.incomeTrendData.values.length - 1]
          : 0
      } catch (e) {
        this.incomeTrendData = { dates: [], values: [] }
        this.panelData.todayIncome = 0
      }
    },
    async loadStatusCount() {
      try {
        const res = await getStatusCount()
        const data = Array.isArray(res.data) ? res.data : []
        this.statusData = data.map(item => ({
          name: this.translateStatus(item.status),
          value: Number(item.count || 0)
        }))
      } catch (e) {
        this.statusData = []
      }
    },
    async loadPanelSummary() {
      try {
        const [deviceRes, memberRes, orderRes] = await Promise.all([
          listDevice({ pageNum: 1, pageSize: 1 }),
          listMember({ pageNum: 1, pageSize: 1 }),
          listOrder({ pageNum: 1, pageSize: 10000 })
        ])
        this.panelData.totalDevices = Number(deviceRes.total || 0)
        this.panelData.totalMembers = Number(memberRes.total || 0)
        this.panelData.todayPower = this.calcTodayPower(
          Array.isArray(orderRes.rows) ? orderRes.rows : []
        )
      } catch (e) {
        this.panelData.totalDevices = 0
        this.panelData.totalMembers = 0
        this.panelData.todayPower = 0
      }
    },
    calcTodayPower(orderRows) {
      const today = this.getTodayString()
      return orderRows.reduce((sum, item) => {
        const createTime = item.createTime || ""
        if (String(createTime).slice(0, 10) === today) {
          return sum + Number(item.totalPower || 0)
        }
        return sum
      }, 0)
    },
    getTodayString() {
      const date = new Date()
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, "0")
      const day = String(date.getDate()).padStart(2, "0")
      return year + "-" + month + "-" + day
    },
    translateStatus(status) {
      const map = {
        0: "空闲",
        1: "占用",
        2: "故障",
        idle: "空闲",
        busy: "占用",
        fault: "故障",
        free: "空闲",
        using: "占用",
        unknown: "未知"
      }
      return map[String(status)] || String(status || "未知")
    },
    initIncomeTrendChart() {
      if (!this.$refs.incomeTrendChart) return
      if (this.incomeTrendChart) this.incomeTrendChart.dispose()
      this.incomeTrendChart = echarts.init(this.$refs.incomeTrendChart)
      this.incomeTrendChart.setOption({
        tooltip: { trigger: "axis" },
        grid: { left: "4%", right: "4%", bottom: "6%", containLabel: true },
        xAxis: {
          type: "category",
          boundaryGap: false,
          data: this.incomeTrendData.dates
        },
        yAxis: {
          type: "value",
          axisLabel: { formatter: "¥ {value}" }
        },
        series: [
          {
            name: "收入",
            type: "line",
            smooth: true,
            data: this.incomeTrendData.values,
            itemStyle: { color: "#409EFF" },
            areaStyle: { color: "rgba(64,158,255,0.15)" }
          }
        ]
      })
    },
    initStatusPieChart() {
      if (!this.$refs.statusPieChart) return
      if (this.statusPieChart) this.statusPieChart.dispose()
      this.statusPieChart = echarts.init(this.$refs.statusPieChart)
      this.statusPieChart.setOption({
        tooltip: { trigger: "item", formatter: "{b}: {c}台 ({d}%)" },
        legend: {
          orient: "vertical",
          right: 10,
          top: "center"
        },
        series: [
          {
            name: "设备状态",
            type: "pie",
            radius: ["45%", "70%"],
            center: ["35%", "50%"],
            avoidLabelOverlap: false,
            label: { show: false },
            emphasis: {
              label: { show: true, fontSize: 14, fontWeight: "bold" }
            },
            labelLine: { show: false },
            data: this.statusData
          }
        ]
      })
    },
    handleResize() {
      if (this.incomeTrendChart) this.incomeTrendChart.resize()
      if (this.statusPieChart) this.statusPieChart.resize()
    },
    formatAmount(value) {
      return Number(value || 0).toFixed(2)
    }
  }
}
</script>

<style scoped lang="scss">
.dashboard-container {
  background-color: #f5f7fa;
  min-height: calc(100vh - 84px);
}

.panel-group {
  margin-bottom: 16px;
}

.panel-card {
  border-radius: 8px;
  color: #fff;

  .panel-title {
    font-size: 14px;
    opacity: 0.9;
  }

  .panel-value {
    margin-top: 10px;
    font-size: 28px;
    font-weight: 600;
    line-height: 1;
  }
}

.income {
  background: linear-gradient(135deg, #2d8cf0, #57a3f3);
}

.device {
  background: linear-gradient(135deg, #19be6b, #36d399);
}

.power {
  background: linear-gradient(135deg, #ff9900, #ffb547);
}

.member {
  background: linear-gradient(135deg, #909399, #a6a9ad);
}

.chart-row {
  .chart-card {
    min-height: 420px;
    border-radius: 8px;
  }
}

.card-header {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.chart-box {
  width: 100%;
  height: 360px;
}
</style>
