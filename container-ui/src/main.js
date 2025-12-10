import 'element-plus/dist/index.css'
import './assets/global.css'
import ElementPlus from 'element-plus'
import { createApp } from 'vue'
import App from './App.vue'
import axios from 'axios'
import router from './router'
import store from './store'
axios.defaults.baseURL = 'http://localhost:8080';
const app=createApp(App)
app.use(router)
app.use(ElementPlus)
app.use(store)
app.mount('#app')
