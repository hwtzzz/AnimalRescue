import request from '@/api/request.js'

export const getAllVolunteer = function (currentPage, pageSize) {
    return request.get('/volunteer/getAllVolunteer/' + currentPage + '/' + pageSize, {
    })
}

export const updateVolunteerStatus = function (volunteerId, status) {
    return request.get('/volunteer/updateVolunteerStatus/' + volunteerId + '/' + status, {
    })
}

export const getVolunteerByStatus = function (status) {
    return request.get('/volunteer/getVolunteerByStatus/' + status, {
    })
}

export const addVolunteer = function (userId) {
    return request.get('/volunteer/addVolunteer/' + userId, {
    })
}