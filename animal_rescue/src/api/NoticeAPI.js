import request from '@/api/request.js'

//获取所有用户信息
export const getAllNotice = function (currentPage  , pageSize) {
  return request.get('/notice/getAllNotice/' + currentPage + '/' + pageSize, {
  })
}

//添加用户信息
export const addNotice = function (noticeInfo) {
  return request({
    url: '/notice/addNotice',
    method: 'POST',
    data: noticeInfo,
    header: { 'Content-Type': 'multipart/form-data; boundary=----WebKitFormBoundaryVCFSAonTuDbVCoAN' }
  })
}

//修改用户信息
export const updateNotice = function (noticeInfo) {
  return request({
    url: '/notice/updateNotice',
    method: 'POST',
    data: noticeInfo,
    header: { 'Content-Type': 'multipart/form-data; boundary=----WebKitFormBoundaryVCFSAonTuDbVCoAN' }
  })
}

//删除用户
export const deleteNotice = function (noticeId) {
  return request.get('/notice/deleteNotice/' + noticeId, {
  })
}

export const searchNotice = function (title) {
  return request.get('/notice/searchNotice/' + title, {
  })
}

export const getNoticeList = function () {
  return request.get('/notice/getNoticeList', {
  })
}

export const getNoticeById = function (noticeId) {
  return request.get('/notice/getNoticeById/' + noticeId, {
  })
}