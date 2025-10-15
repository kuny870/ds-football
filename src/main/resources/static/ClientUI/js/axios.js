const _axiosParams = _getParamObject();
const _axiosApi = axios.create({
    baseURL: _axiosParams.domain,
});

async function apiGet(path, params) {
    let config = {
        params: _axiosMakeParam(params),
        headers: _axiosMakeHeader()
    }
    return _axiosApi.get(path, config);
}

async function apiPost(path, params, config) {
    config = _axiosMakeConfig();
    return _axiosApi.post(path, _axiosMakeParam(params), config);
}

async function apiPostForm(path, form, config) {
    config = _axiosMakeConfig(config, true);
    return _axiosApi.post(path, form, config);
}

async function apiPostDownload(path, params, config) {
    config = _axiosMakeConfig();
    config = {
        ...config,
        responseType: 'blob',
        withCredentials: true,
    }
    return _axiosApi.post(path, _axiosMakeParam(params), config);
}

async function apiPut(path, params, config) {
    config = _axiosMakeConfig();
    return _axiosApi.put(path, _axiosMakeParam(params), config);
}

async function apiPutForm(path, form, config) {
    config = _axiosMakeConfig(config, true);
    return _axiosApi.put(path, form, config);
}

async function apiPatch(path, params, config) {
    config = _axiosMakeConfig();
    return _axiosApi.patch(path, _axiosMakeParam(params), config);
}

async function apiPatchForm(path, form, config) {
    config = _axiosMakeConfig(config, true);
    return _axiosApi.patch(path, form, config);
}

async function apiDelete(path, params) {
    let config = {
        params: _axiosMakeParam(params),
        headers: _axiosMakeHeader()
    }
    return _axiosApi.delete(path, config);
}

function makeObjectData(queryString, json) {
    json = json ? json : {};
    let queryArr = [];
    if (queryString) {
        queryArr = queryString.split("&");
    }
    for (let i = 0; i < queryArr.length; i++) {
        let arr = queryArr[i].split("=");
        json[arr[0]] = decodeURI(arr[1]);
    }
    return json;
}

function makeFormData(queryString, form) {
    form = form ? form : new FormData();
    let queryArr = [];
    if (queryString) {
        queryArr = queryString.split("&");
    }
    for (let i = 0; i < queryArr.length; i++) {
        let arr = queryArr[i].split("=");
        form.append(arr[0], decodeURI(arr[1]));
    }
    return form;
}

function appendFileForm(fileSelector, name, form) {
    form = form ? form : new FormData();
    name = name ? name : "file";
    $(fileSelector).each(function (idx, file) {
        if (file && file.files && file.files[0]) {
            form.append(name, file.files[0]);
        }
    });
    return form;
}

function appendDropzoneFileForm(myDropzone, name, form) {
    form = form ? form : new FormData();
    name = name ? name : "file";
    let isDropzone = false;
    $(myDropzone.getRejectedFiles()).each(function (idx, file) {
        if (file) {
            isDropzone = true;
            form.append(name, file);
        }
    });
    if (!isDropzone) {
        $(myDropzone.getAcceptedFiles()).each(function (idx, file) {
            if (file) {
                form.append(name, file);
            }
        });
    }
    return form;
}

function _axiosMakeConfig(config, isForm) {
    config = config || {};
    config = {
        ...config,
        headers: _axiosMakeHeader(isForm)
    }
    return config;
}

function _axiosMakeHeader(isForm) {
    let header = {}
    const token = sessionStorage.getItem('token');
    // const token = getCookie('token');
    if (token) {
        header["Authorization"] = `Bearer ${token}`;
    }
    header["Content-Type"] = 'charset=utf-8';
    if (isForm) {
        header["Content-Type"] = "multipart/form-data";
    } else {
        header["Content-Type"] = "application/json";
    }
    return header;
}

function _axiosMakeParam(param) {
    param = param ? param : {};
    return param;
}