import request from '@/utils/request'

// 查询设备供应商管理列表
export function listSupplier(query) {
  return request({
    url: '/system/supplier/list',
    method: 'get',
    params: query
  })
}

// 查询设备供应商管理详细
export function getSupplier(supplierId) {
  return request({
    url: '/system/supplier/' + supplierId,
    method: 'get'
  })
}

// 新增设备供应商管理
export function addSupplier(data) {
  return request({
    url: '/system/supplier',
    method: 'post',
    data: data
  })
}

// 修改设备供应商管理
export function updateSupplier(data) {
  return request({
    url: '/system/supplier',
    method: 'put',
    data: data
  })
}

// 删除设备供应商管理
export function delSupplier(supplierId) {
  return request({
    url: '/system/supplier/' + supplierId,
    method: 'delete'
  })
}
