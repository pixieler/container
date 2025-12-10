import { createStore } from 'vuex';

// 创建 Vuex store
const store = createStore({
    state() {
        return {
            menu: [] // 初始化状态
        };
    },
    mutations: {
        // 定义变更，用于同步地修改状态
        setMenu(state, menu) {
            state.menu = menu;
        }
    },
    getters: {
        // 定义 getters，用于从状态中派生出新的状态
        getMenu(state) {
            return state.menu;
        }
    }
});
export default store;
