package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.a;
import defpackage.fctl;
import defpackage.fcxy;
import defpackage.fcyl;
import defpackage.fdin;
import defpackage.fdjq;
import defpackage.fdjy;
import defpackage.fdli;
import defpackage.qam;
import defpackage.qan;
import defpackage.qap;
import defpackage.qaq;
import defpackage.qas;
import defpackage.qbx;
import defpackage.qee;
import defpackage.qgr;
import defpackage.qjn;
import defpackage.qjo;
import defpackage.qmh;
import defpackage.qmi;
import defpackage.qmj;
import defpackage.qml;
import defpackage.qmm;
import defpackage.qmn;
import defpackage.qmt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {
    private final WorkerParameters e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.e = workerParameters;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.CoroutineWorker
    public final Object c(fcxy fcxyVar) {
        return fdin.a(fdli.b(h()), new qmi(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(qaq qaqVar, qgr qgrVar, qjn qjnVar, fcxy fcxyVar) {
        qmj qmjVar;
        if (fcxyVar instanceof qmj) {
            qmjVar = (qmj) fcxyVar;
            int i = qmjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                qmjVar.c = i - Integer.MIN_VALUE;
            } else {
                qmjVar = new qmj(this, fcxyVar);
            }
        }
        Object objA = qmjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = qmjVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            qml qmlVar = new qml(qaqVar, qgrVar, qjnVar, null);
            qmjVar.c = 1;
            objA = fdjy.a(qmlVar, qmjVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) {
        qmm qmmVar;
        ConstraintTrackingWorker constraintTrackingWorker;
        CancellationException cancellationException;
        Object obj;
        int i;
        if (fcxyVar instanceof qmm) {
            qmmVar = (qmm) fcxyVar;
            int i2 = qmmVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qmmVar.d = i2 - Integer.MIN_VALUE;
            } else {
                qmmVar = new qmm(this, fcxyVar);
            }
        }
        Object objA = qmmVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = qmmVar.d;
        if (i3 == 0) {
            fctl.b(objA);
            String strD = f().d("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (strD == null || strD.length() == 0) {
                String str = qmt.a;
                qas.c();
                Log.e(str, "No worker to delegate to.");
                return new qam();
            }
            qee qeeVarM = qee.m(this.a);
            qjo qjoVarD = qeeVarM.e.D();
            String string = g().toString();
            string.getClass();
            qjn qjnVarB = qjoVarD.b(string);
            if (qjnVarB == null) {
                return new qam();
            }
            qgr qgrVar = new qgr(qeeVarM.l);
            if (!qgrVar.b(qjnVarB)) {
                qas.c().a(qmt.a, a.a(strD, "Constraints not met for delegate ", ". Requesting retry."));
                return new qan();
            }
            String strConcat = "Constraints met for delegate ".concat(strD);
            qas.c().a(qmt.a, strConcat);
            try {
                qbx qbxVar = this.b.h;
                Context context = this.a;
                context.getClass();
                qaq qaqVarB = qbxVar.b(context, strD, this.e);
                Executor executor = this.e.j.d;
                executor.getClass();
                try {
                    fdjq fdjqVarB = fdli.b(executor);
                    constraintTrackingWorker = this;
                    try {
                        qmn qmnVar = new qmn(constraintTrackingWorker, qaqVarB, qgrVar, qjnVarB, null);
                        qmmVar.a = qaqVarB;
                        qmmVar.d = 1;
                        objA = fdin.a(fdjqVarB, qmnVar, qmmVar);
                        if (objA == fcylVar) {
                            return fcylVar;
                        }
                        obj = qaqVarB;
                        return (qap) objA;
                    } catch (CancellationException e) {
                        e = e;
                        cancellationException = e;
                        obj = qaqVarB;
                        if (!j()) {
                            if (Build.VERSION.SDK_INT >= 31) {
                            }
                            ((qaq) obj).i(i);
                        }
                        if (cancellationException instanceof qmh) {
                        }
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    constraintTrackingWorker = this;
                }
            } catch (Throwable unused) {
                qas.c().a(qmt.a, "No worker to delegate to.");
                return new qam();
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = qmmVar.a;
            try {
                fctl.b(objA);
                constraintTrackingWorker = this;
                try {
                    return (qap) objA;
                } catch (CancellationException e3) {
                    cancellationException = e3;
                }
            } catch (CancellationException e4) {
                cancellationException = e4;
                constraintTrackingWorker = this;
            }
        }
        if (!j() || (cancellationException instanceof qmh)) {
            if (Build.VERSION.SDK_INT >= 31) {
                i = -512;
            } else if (j()) {
                i = constraintTrackingWorker.c.get();
            } else {
                if (!(cancellationException instanceof qmh)) {
                    throw new IllegalStateException("Unreachable");
                }
                i = ((qmh) cancellationException).a;
            }
            ((qaq) obj).i(i);
        }
        if (cancellationException instanceof qmh) {
            throw cancellationException;
        }
        return new qan();
    }
}
