import request from '@/utils/request'

// 查询运营商管理列表
export function listOperator(query) {
  return request({
    url: '/system/operator/list',
    method: 'get',
    params: query
  })
}

// 查询运营商管理详细
export function getOperator(operatorId) {
  return request({
    url: '/system/operator/' + operatorId,
    method: 'get'
  })
}

// 新增运营商管理
export function addOperator(data) {
  return request({
    url: '/system/operator',
    method: 'post',
    data: data
  })
}

// 修改运营商管理
export function updateOperator(data) {
  return request({
    url: '/system/operator',
    method: 'put',
    data: data
  })
}

// 删除运营商管理
export function delOperator(operatorId) {
  return request({
    url: '/system/operator/' + operatorId,
    method: 'delete'
  })
}
