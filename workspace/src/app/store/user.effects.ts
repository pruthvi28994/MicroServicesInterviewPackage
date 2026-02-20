import { inject, PLATFORM_ID } from "@angular/core";
import { Actions, createEffect, ofType } from "@ngrx/effects";
import * as AuthActions from "./ngrx.actions";
import { tap } from "rxjs";
import { isPlatformBrowser } from "@angular/common";

export const AuthEffects = createEffect(
    () => {
        const actions$ = inject(Actions);
        const platformId = inject(PLATFORM_ID);

        return actions$.pipe(
            ofType(AuthActions.loginSuccess, AuthActions.setUser, AuthActions.logout),
            tap(action => {
                if (isPlatformBrowser(platformId)) {
                    if (action.type === AuthActions.loginSuccess.type || action.type === AuthActions.setUser.type) {
                        localStorage.setItem('currentUser', JSON.stringify(action.user));
                    }
                    if (action.type === AuthActions.logout.type) {
                        localStorage.removeItem('currentUser');
                    }
                }
            })
        );
    },
    { dispatch: false }
);
