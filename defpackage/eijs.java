package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eijs {
    public final eopy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eijs(eopy eopyVar) {
        this.a = eopyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijq a(eijs... eijsVarArr) {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        for (eijs eijsVar : eijsVarArr) {
            ekfwVar.h(eijsVar.a);
        }
        ekgb ekgbVarG = ekfwVar.g();
        eorz eorzVar = eopy.a;
        return new eijq(new eops(ekgbVarG));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijs c(ListenableFuture listenableFuture) {
        return new eijs(new eopy(listenableFuture));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijs d(eopn eopnVar, Executor executor) {
        return new eijs(eopy.c(eiid.f(eopnVar), executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eijs e(final eopk eopkVar, Executor executor) {
        long j = eiid.a;
        final eifn eifnVarE = eidc.e();
        return new eijs(eopy.d(new eopk() { // from class: eihm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // defpackage.eopk
            public final eopy a(eopt eoptVar) {
                long j2 = eiid.a;
                eoptVar.getClass();
                eifn eifnVarH = eidc.h(eidc.b(), eifnVarE);
                try {
                    return eopkVar.a(eoptVar);
                } finally {
                }
            }
        }, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eijs b(Class cls, eopo eopoVar, Executor executor) {
        return new eijs(this.a.a(cls, eiid.g(eopoVar), executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eijs f(eopo eopoVar, Executor executor) {
        return new eijs(this.a.e(eiid.g(eopoVar), executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eijs g(eopl eoplVar, Executor executor) {
        return new eijs(this.a.f(eiid.e(eoplVar), executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju h() {
        return eiju.g(this.a.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PropagatedClosingFuture[" + this.a.toString() + "]";
    }
}
