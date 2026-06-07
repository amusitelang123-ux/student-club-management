// 基础 API 请求封装
const API = {
    base: '',

    async request(method, url, body) {
        const opts = {
            method,
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin'
        };
        if (body) opts.body = JSON.stringify(body);

        const res = await fetch(API.base + url, opts);
        const data = await res.json();

        if (data.code === 401) {
            // 未登录，跳转
            if (url.startsWith('/admin/')) {
                location.href = '/admin/login.html';
            } else {
                location.href = '/user/login.html';
            }
        }
        return data;
    },

    get(url)    { return API.request('GET', url); },
    post(url, body)  { return API.request('POST', url, body); },
    put(url, body)   { return API.request('PUT', url, body); },
    del(url)   { return API.request('DELETE', url); }
};
