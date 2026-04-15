import request from '@/utils/request'

// 查询设备维护记录列表
export function listMaintenance(query) {
  return request({
    url: '/system/maintenance/list',
    method: 'get',
    params: query
  })
}

// 查询设备维护记录详细
export function getMaintenance(maintenanceId) {
  return request({
    url: '/system/maintenance/' + maintenanceId,
    method: 'get'
  })
}

// 新增设备维护记录
export function addMaintenance(data) {
  return request({
    url: '/system/maintenance',
    method: 'post',
    data: data
  })
}

// 修改设备维护记录
export function updateMaintenance(data) {
  return request({
    url: '/system/maintenance',
    method: 'put',
    data: data
  })
}

// 删除设备维护记录
export function delMaintenance(maintenanceId) {
  return request({
    url: '/system/maintenance/' + maintenanceId,
    method: 'delete'
  })
}
