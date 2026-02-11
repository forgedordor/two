package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsuv extends dsuq {
    public final Context a;
    public final eosc b;
    public final fcsu c;
    public volatile dzwt d;
    dbyl e;
    dbyl f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsuv(Context context, fcsu fcsuVar, eosc eoscVar) {
        this.a = context;
        this.c = fcsuVar;
        this.b = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsuq
    public final ListenableFuture a(final dsup dsupVar, ListenableFuture listenableFuture) {
        return eooh.g(eooq.g(listenableFuture, new eooz() { // from class: dsus
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ListenableFuture listenableFutureA;
                final dsty dstyVar = (dsty) obj;
                int i = dstyVar.b;
                final dsuv dsuvVar = this.a;
                if (i == 1) {
                    listenableFutureA = eork.i(true);
                } else {
                    dzwt dzwtVar = dsuvVar.d;
                    if (dzwtVar == null) {
                        synchronized (dsuvVar) {
                            dzwtVar = dsuvVar.d;
                            if (dzwtVar == null) {
                                dzwtVar = new dzwt();
                                dsuvVar.d = dzwtVar;
                            }
                        }
                    }
                    listenableFutureA = dzwtVar.a(dsuvVar.a, ((Boolean) dsuvVar.c.b()).booleanValue(), true);
                }
                final dsup dsupVar2 = dsupVar;
                return eooq.g(listenableFutureA, new eooz() { // from class: dsur
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
                    @Override // defpackage.eooz
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final ListenableFuture a(Object obj2) {
                        if (!((Boolean) obj2).booleanValue()) {
                            return eorv.a;
                        }
                        dsty dstyVar2 = dstyVar;
                        dbyl dbylVarB = dsuvVar.b(dstyVar2);
                        if (dbylVarB == null) {
                            return eorv.a;
                        }
                        dsun dsunVar = (dsun) dsupVar2;
                        dbyk dbykVarK = dbylVarB.k(dsunVar.b, (dbzz) ejwi.i(null).e(new dbzz() { // from class: dsuu
                            @Override // defpackage.dbzz
                            public final void a(evqs evqsVar) {
                            }
                        }));
                        dbykVarK.k = dsunVar.a;
                        emky emkyVar = dsunVar.c;
                        if (emkyVar != null) {
                            dbykVarK.d = emkyVar;
                        }
                        Integer num = dsunVar.d;
                        if (num != null) {
                            dbykVarK.j(num.intValue());
                        }
                        eyek eyekVar = dsunVar.e;
                        if (eyekVar != eyek.DEFAULT) {
                            dbykVarK.l = eyekVar;
                        }
                        if (!((dbyl) dbykVarK.a).e()) {
                            dbykVarK.i(dsunVar.f);
                        }
                        int[] iArr = dsunVar.g;
                        if (iArr != null) {
                            for (int i2 : iArr) {
                                if (dbykVarK.e == null) {
                                    dbykVarK.e = new ArrayList();
                                }
                                dbykVarK.e.add(Integer.valueOf(i2));
                            }
                        }
                        dbyw dbywVar = dsunVar.h;
                        if (dbywVar != null) {
                            eyen eyenVarB = dbywVar.b();
                            eyen eyenVar = eyen.EVENT_OVERRIDE;
                            if (eyenVarB != eyenVar) {
                                eyen eyenVarB2 = dbywVar.b();
                                eyen eyenVar2 = eyen.EVENT_DEFERRING;
                                if (eyenVarB2 == eyenVar2) {
                                    dbykVarK.n = dbywVar;
                                } else {
                                    Log.e("AbstractLogEventBuilder", "The given event-level ProductIdOrigin value " + dbywVar.b().toString() + " is not one of the values expected for a value set at the event-level: " + String.valueOf(eyenVar) + " or " + String.valueOf(eyenVar2));
                                }
                            }
                        }
                        int i3 = dstyVar2.b - 1;
                        if (i3 == 0) {
                            dbykVarK.h(dstyVar2.a);
                        } else if (i3 == 1) {
                            dbykVarK.h(null);
                        } else if (i3 != 2) {
                            throw new IllegalArgumentException("Dropped logs must not be logged.");
                        }
                        if (Log.isLoggable("Logging.Clearcut", 3)) {
                            Log.d("Logging.Clearcut", dbykVarK.toString());
                        }
                        return drgi.a(dbykVarK.c());
                    }
                }, dsuvVar.b);
            }
        }, this.b), dcff.class, new eooz() { // from class: dsut
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) throws dcff {
                dcff dcffVar = (dcff) obj;
                int iA = dcffVar.a();
                if (iA != 17 && iA != 31003) {
                    throw dcffVar;
                }
                if (Log.isLoggable("Logging.Clearcut", 3)) {
                    Log.d("Logging.Clearcut", "Could not log data.", dcffVar);
                }
                return eorv.a;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized dbyl b(dsty dstyVar) {
        int i = dstyVar.b - 1;
        if (i == 0 || i == 1) {
            if (this.e == null) {
                Context context = this.a;
                List list = dbyl.m;
                this.e = new dbyi(context, "NOOP_LOG_SOURCE_NAME").c();
            }
            return this.e;
        }
        if (i != 2) {
            return null;
        }
        if (this.f == null) {
            this.f = dbyl.l(this.a, "NOOP_LOG_SOURCE_NAME");
        }
        return this.f;
    }
}
