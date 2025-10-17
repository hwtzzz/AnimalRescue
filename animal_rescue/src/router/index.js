import Admin from '@/components/admin/Admin.vue'
import Adopt from '@/components/admin/Adopt.vue'
import Animal from '@/components/admin/Animal.vue'
import Notice from '@/components/admin/Notice.vue'
import User from '@/components/admin/User.vue'
import Volunteer from '@/components/admin/Volunteer.vue'
import ChangePassword from '@/components/ChangePassword.vue'
import Chat from '@/components/Chat.vue'
import AdoptCenter from '@/components/user/AdoptCenter.vue'
import Adopted from '@/components/user/Adopted.vue'
import Recruitment from '@/components/user/Recruitment.vue'
import UpdateMyInfo from '@/components/user/UpdateMyInfo.vue'
import UserIndex from '@/components/user/UserIndex.vue'
import UserNotice from '@/components/user/UserNotice.vue'
import AdminHome from '@/views/AdminHome.vue'
import Login from '@/views/Login.vue'
import Register from '@/views/Register.vue'
import UserHome from '@/views/UserHome.vue'
import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: '默认登录页',
    component: Login
  },
  {
    path: '/login',
    name: '登录页',
    component: Login
  },
  {
    path: '/register',
    name: '注册页',
    component: Register
  },
  {
    path: '/adminHome',
    name: '管理员页面',
    component: AdminHome,
    redirect: '/adminHome/user',
    children: [
      {
        path: 'user',
        component: User,
        meta: {
          title: '用户管理'
        }
      },
      {
        path: 'admin',
        component: Admin,
        meta: {
          title: '管理员管理'
        }
      },
      {
        path: 'animal',
        component: Animal,
        meta: {
          title: '动物管理'
        }
      },
      {
        path: 'notice',
        component: Notice,
        meta: {
          title: '公告管理'
        }
      },
      {
        path: 'chat',
        component: Chat,
        meta: {
          title: '在线咨询'
        }
      },
      {
        path: 'volunteer',
        component: Volunteer,
        meta: {
          title: '志愿者申请'
        }
      },
      {
        path: 'adopt',
        component: Adopt,
        meta: {
          title: '领养申请'
        }
      },
      {
        path: 'changePassword',
        component: ChangePassword,
        meta: {
          title: '更改密码'
        }
      },
    ]
  },
  {
    path: '/userHome',
    name: '用户页面',
    component: UserHome,
    redirect: '/userHome/userIndex',
    children: [
      {
        path: 'userIndex',
        component: UserIndex,
        meta: {
          title: '用户主页'
        }
      },
      {
        path: 'changePassword',
        component: ChangePassword,
        meta: {
          title: '更改密码'
        }
      },
      {
        path: 'updateMyInfo',
        component: UpdateMyInfo,
        meta: {
          title: '个人信息更改'
        }
      },
      {
        path: 'adoptCenter',
        component: AdoptCenter,
        meta: {
          title: '领养中心'
        }
      },
      {
        path: 'chat',
        component: Chat,
        meta: {
          title: '在线咨询'
        }
      },
      {
        path: 'adopted',
        component: Adopted,
        meta: {
          title: '已救助动物'
        }
      },
      {
        path: 'recruitment',
        component: Recruitment,
        meta: {
          title: '志愿者招募'
        }
      },
      {
        path: 'userNotice',
        component: UserNotice,
        meta: {
          title: '平台公告'
        }
      },
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

const originalPush = VueRouter.prototype.push
// 解决ElementUI导航栏中的vue-router在3.0版本以上重复点菜单报错问题
VueRouter.prototype.push = function push(location) {
  return originalPush.call(this, location).catch(err => err)
}

//路由守卫
router.beforeEach((to, from, next) => {
  const pathArr = ['/adminHome', '/userHome']
  const token = localStorage.user
  const token2 = localStorage.admin
  if (pathArr.indexOf(to.path) != -1) {
    if (token || token2) {
      next()
    } else {
      //解决重复路由报错 将错误抛出
      router.push({
        path: '/login'
      }
      ).catch(err => { })
    }
  } else {
    next()
  }
})

export default router
