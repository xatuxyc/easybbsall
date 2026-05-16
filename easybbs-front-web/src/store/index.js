import { createStore } from "vuex";

export default createStore({
    state: {
        
        loginUserInfo: null,
        
        showLogin: false,
        
        boardList: [],
        
        activePboardId: 0,
        
        activeBoardId: 0,
        
        messageCountInfo: {},
        
        sysSetting: {},
    },
    getters: {
        getLoginUserInfo: (state) => {
            return state.loginUserInfo;
        },
        getBoardList: (state) => {
            return state.boardList;
        },
        getSubBoardList: (state) => (boardId) => {
            let board = state.boardList.find(item => {
                return item.boardId == boardId;
            })
            return board ? board.children : [];
        },
        getActivePboardId: (state) => {
            return state.activePboardId;
        },
        getActiveBoardId: (state) => {
            return state.activeBoardId;
        },
        getMessageCountInfo: (state) => {
            return state.messageCountInfo;
        },
    },
    mutations: {
        updateLoginUserInfo(state, value) {
            state.loginUserInfo = value;
        },
        showLogin(state, value) {
            state.showLogin = value;
        },
        saveBoardList(state, value) {
            state.boardList = value;
        },
        setActivePboardId: (state, value) => {
            state.activePboardId = value;
        },
        setActiveBoardId: (state, value) => {
            state.activeBoardId = value;
        },
        
        updateMessageCountInfo: (state, value) => {
            state.messageCountInfo = value;
        },
        readMessage: (state, value) => {
            state.messageCountInfo.total = state.messageCountInfo.total - state.messageCountInfo[value]
            state.messageCountInfo[value] = 0;
        },
        saveSysSetting: (state, value) => {
            state.sysSetting = value;
        }
    },
    actions: {},
    modules: {}
})