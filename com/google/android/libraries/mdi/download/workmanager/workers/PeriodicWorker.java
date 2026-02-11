package com.google.android.libraries.mdi.download.workmanager.workers;

import android.content.Context;
import android.util.Log;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.dtsl;
import defpackage.eika;
import defpackage.ejvr;
import defpackage.eooy;
import defpackage.eork;
import defpackage.eosc;
import defpackage.pzs;
import defpackage.qam;
import defpackage.qaq;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class PeriodicWorker extends qaq {
    public final dtsl e;
    private final Executor f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PeriodicWorker(Context context, WorkerParameters workerParameters, dtsl dtslVar, eosc eoscVar) {
        super(context, workerParameters);
        this.e = dtslVar;
        this.f = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final ListenableFuture b() {
        Log.d("MddPeriodicWorker", "PeriodicWorker: startWork");
        final pzs pzsVarF = f();
        final String strD = pzsVarF.d("MDD_TASK_TAG_KEY");
        if (strD == null) {
            Log.e("MddPeriodicWorker", "can't find MDD task tag");
            return eork.i(new qam());
        }
        eooy eooyVar = new eooy() { // from class: dvbd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
            @Override // defpackage.eooy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a() {
                char c;
                ejwi ejwiVarJ;
                pzs pzsVar = pzsVarF;
                long jB = pzsVar.b("MDD_TASK_PERIOD_HOURS_KEY", -1L);
                if (jB == -1) {
                    Log.w("MddPeriodicWorker", "can't find MDD task info");
                    ejwiVarJ = ejud.a;
                } else {
                    String strD2 = pzsVar.d("MDD_TASK_NETWORK_STATE_KEY");
                    if (strD2 == null) {
                        Log.e("MddPeriodicWorker", "can't find MDD task network state");
                        ejwiVarJ = ejud.a;
                    } else {
                        int iHashCode = strD2.hashCode();
                        int i = 2;
                        int i2 = 1;
                        if (iHashCode == -553837936) {
                            if (strD2.equals("NETWORK_STATE_UNMETERED")) {
                                c = 1;
                            }
                            if (c != 0) {
                            }
                            ejwiVarJ = ejwi.j(new dtmx(jB, i2, pzsVar.h("MDD_TASK_REQUIRES_BATTERY_NOT_LOW_KEY"), pzsVar.h("MDD_TASK_REQUIRES_CHARGING_KEY"), pzsVar.h("MDD_TASK_REQUIRES_DEVICE_IDLE_KEY")));
                        } else if (iHashCode != 494669930) {
                            c = (iHashCode == 534741005 && strD2.equals("NETWORK_STATE_ANY")) ? (char) 2 : (char) 65535;
                            if (c != 0) {
                                if (c != 1) {
                                    if (c != 2) {
                                        throw new IllegalArgumentException();
                                    }
                                    i = 3;
                                }
                                i2 = i;
                            }
                            ejwiVarJ = ejwi.j(new dtmx(jB, i2, pzsVar.h("MDD_TASK_REQUIRES_BATTERY_NOT_LOW_KEY"), pzsVar.h("MDD_TASK_REQUIRES_CHARGING_KEY"), pzsVar.h("MDD_TASK_REQUIRES_DEVICE_IDLE_KEY")));
                        } else {
                            if (strD2.equals("NETWORK_STATE_CONNECTED")) {
                                c = 0;
                            }
                            if (c != 0) {
                            }
                            ejwiVarJ = ejwi.j(new dtmx(jB, i2, pzsVar.h("MDD_TASK_REQUIRES_BATTERY_NOT_LOW_KEY"), pzsVar.h("MDD_TASK_REQUIRES_CHARGING_KEY"), pzsVar.h("MDD_TASK_REQUIRES_DEVICE_IDLE_KEY")));
                        }
                    }
                }
                return this.a.e.m(strD, ejwiVarJ);
            }
        };
        Executor executor = this.f;
        return eika.j(eika.i(eooyVar, executor), new ejvr() { // from class: dvbe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return new qao();
            }
        }, executor);
    }
}
