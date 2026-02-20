// Selectors are functions that take the entire state and return a slice of it. They are used to query the store for specific pieces of data, and they can be memoized for performance optimization.

import { createSelector, createFeatureSelector } from "@ngrx/store";
import { AppState } from "./ngrx.state";
import exp from "constants";

export const selectAuthState = createFeatureSelector<AppState>('auth');

export const selectCurrentUser = createSelector(
    selectAuthState,
    (state: AppState) => state.user
);

export const selectAuthLoading = createSelector(
    selectAuthState,
    (state: AppState) => state.loading
);

export const isLoggedIn = createSelector(
    selectAuthState,
    (state: AppState) => state.loggedIn
);

export const selectCounterState = createSelector(
    selectAuthState,
    (state: AppState) => state.counter
);