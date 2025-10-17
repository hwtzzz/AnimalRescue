import request from '@/api/request.js'

export const getAllAdopt = function (currentPage, pageSize) {
    return request.get('/adopt/getAllAdopt/' + currentPage + '/' + pageSize, {
    })
}

export const getAdoptByApply = function (apply) {
    return request.get('/adopt/getAdoptByApply/' + apply, {
    })
}

export const updateAdoptApply = function (adoptId , apply) {
    return request.get('/adopt/updateAdoptApply/' + adoptId + '/' + apply, {
    })
}

export const applyAdopt = function (animalId , userId) {
    return request.get('/adopt/applyAdopt/' + animalId + '/' + userId, {
    })
}