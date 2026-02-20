import * as AuthActions from "./ngrx.actions";
import { createReducer, on } from "@ngrx/store";
import { initialAuthState } from "./ngrx.state";

export const authReducer = createReducer(
    initialAuthState,
    // Authentication actions
    on(AuthActions.login, state => ({ ...state, loading: true, error: null })),
    on(AuthActions.loginSuccess, (state, { user }) => ({
        ...state,
        user,
        loading: false,
        error: null
    })),
    on(AuthActions.loginFailure, (state, { error }) => ({
        ...state,
        loading: false,
        error
    })),
    on(AuthActions.logout, state => ({ ...state, user: null, loggedIn: false, counter: 0 })),
    on(AuthActions.setUser, (state, { user }) => ({ ...state, user, loggedIn: true })),

    // Counter actions
    on(AuthActions.incrementCounter, state => ({ ...state, counter: state.counter + 1 })),
    on(AuthActions.decrementCounter, state => ({ ...state, counter: state.counter - 1 })),
    on(AuthActions.resetCounter, state => ({ ...state, counter: 0 }))   
);