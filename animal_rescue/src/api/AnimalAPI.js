import request from '@/api/request.js'

export const getAllAnimal = function (currentPage, pageSize) {
    return request.get('/animal/getAllAnimal/' + currentPage + '/' + pageSize, {
    })
}


export const addAnimal = function (animalInfo) {
    return request({
        url: '/animal/addAnimal',
        method: 'POST',
        data: animalInfo,
        header: { 'Content-Type': 'multipart/form-data; boundary=----WebKitFormBoundaryVCFSAonTuDbVCoAN' }
    })
}


export const updateAnimal = function (animalInfo) {
    return request({
        url: '/animal/updateAnimal',
        method: 'POST',
        data: animalInfo,
        header: { 'Content-Type': 'multipart/form-data; boundary=----WebKitFormBoundaryVCFSAonTuDbVCoAN' }
    })
}


export const deleteAnimal = function (animalId) {
    return request.get('/animal/deleteAnimal/' + animalId, {
    })
}

export const searchAnimal = function (name) {
    return request.get('/animal/searchAnimal/' + name, {
        
    })
}

export const getAnimalList = function () {
    return request.get('/animal/getAnimalList', {
    })
}

export const getAnimalListNotAdopt = function () {
    return request.get('/animal/getAnimalListNotAdopt', {
    })
}

export const getAnimalListAdopt = function () {
    return request.get('/animal/getAnimalListAdopt', {
    })
}