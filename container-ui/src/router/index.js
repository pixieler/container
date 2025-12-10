import {createRouter,createWebHashHistory} from 'vue-router'
const routes=[
    {
        path: '/',
        component: () => import('../view/login.vue')
    },
    {
        path: '/Index',
        component: () => import('../components/Index.vue'),
        children: [
            {
                path: '/Home',
                meta: {title: '首页'},
                component: () => import('../view/Home.vue')

            },
            {
                path: '/Admin',
                name: 'admin',
                meta: {title: '管理员管理'},
                component: () => import('../components/admin/AdminManage.vue')
            },
            {
                path:'/User',
                name:'user',
                meta:{title:'用户管理'},
                component:()=>import('../components/user/UserManage.vue')
            }
        ]
    }
    ]
const router=createRouter({
    routes,
    history: createWebHashHistory()
})
export default router