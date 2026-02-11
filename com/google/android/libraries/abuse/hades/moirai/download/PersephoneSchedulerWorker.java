package com.google.android.libraries.abuse.hades.moirai.download;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.dhnv;
import defpackage.dhpv;
import defpackage.dhpw;
import defpackage.dhqt;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.fctl;
import defpackage.fcxy;
import defpackage.fcyl;
import defpackage.pzs;
import defpackage.qam;
import defpackage.qao;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class PersephoneSchedulerWorker extends CoroutineWorker {
    private static final ekrg e = ekrg.c("com/google/android/libraries/abuse/hades/moirai/download/PersephoneSchedulerWorker");
    private final dhpv f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersephoneSchedulerWorker(Context context, WorkerParameters workerParameters, dhpv dhpvVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        dhpvVar.getClass();
        this.f = dhpvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dhqt dhqtVar;
        if (fcxyVar instanceof dhqt) {
            dhqtVar = (dhqt) fcxyVar;
            int i = dhqtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqtVar.c = i - Integer.MIN_VALUE;
            } else {
                dhqtVar = new dhqt(this, fcxyVar);
            }
        }
        Object obj = dhqtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhqtVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            pzs pzsVarF = f();
            pzsVarF.getClass();
            dhnv dhnvVarB = dhpw.b(pzsVarF);
            if (dhnvVarB == null) {
                ((ekrd) e.j().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneSchedulerWorker", "doWork", 26, "PersephoneSchedulerWorker.kt")).q("ClientId was not found in the input data.");
                return new qam();
            }
            dhpv dhpvVar = this.f;
            dhqtVar.c = 1;
            if (dhpvVar.b(dhnvVarB, dhqtVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return new qao();
    }
}
