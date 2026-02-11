package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import j$.time.Instant;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dian {
    public static final ekhx a = ekhx.r(dbjq.STARTUP, dbjq.TELEDOCTOR);
    public final String b;
    public final dbjt c;
    public final ejwi d;
    public final diaj e;
    public boolean f;
    private final ekhx g;
    private final Random h;
    private String i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dian(String str, dbjt dbjtVar, dbkw dbkwVar, diaj diajVar, ekhx ekhxVar) {
        this.f = true;
        ejwl.m(!TextUtils.isEmpty(str), "Given String is empty or null");
        ejwl.m(true, "Sampling rate should not exceed 1.0");
        this.b = str;
        dbjtVar.getClass();
        this.c = dbjtVar;
        this.d = ejwi.i(dbkwVar);
        this.e = diajVar;
        ekhxVar.getClass();
        this.g = ekhxVar;
        this.f = false;
        this.h = new Random();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(diap diapVar) {
        dibr dibrVar;
        long j;
        diao diaoVar = new diao(diapVar);
        diaoVar.g = this;
        diap diapVarA = diaoVar.a();
        if (this.g.contains(diapVarA.a)) {
            String str = this.b;
            int i = 0;
            while (true) {
                if (i >= diapVarA.b().size()) {
                    dibrVar = null;
                    break;
                }
                dibrVar = (dibr) diapVarA.b().get(i);
                if (dibrVar.d.equals(str)) {
                    break;
                }
                i++;
            }
            if (dibrVar == null) {
                j = 0;
            } else {
                dibt dibtVar = dibrVar.e;
                if (dibtVar == null) {
                    dibtVar = dibt.a;
                }
                j = dibtVar.d;
            }
            if (j <= Instant.now().toEpochMilli()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v57, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0123 A[Catch: all -> 0x01a6, TryCatch #6 {all -> 0x01a6, blocks: (B:41:0x011c, B:43:0x0123, B:45:0x0139), top: B:109:0x011c }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0152 A[PHI: r2
      0x0152: PHI (r2v6 diap) = (r2v5 diap), (r2v8 diap) binds: [B:42:0x0121, B:48:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01be A[Catch: all -> 0x01a4, TryCatch #3 {all -> 0x01a4, blocks: (B:58:0x0153, B:63:0x0163, B:82:0x01af, B:87:0x01d1, B:86:0x01be), top: B:105:0x00b1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final diam b(diap diapVar, dias diasVar, diaj diajVar) throws Throwable {
        int iB;
        diap diapVarA;
        ejwi ejwiVarJ;
        int i;
        int iB2;
        diap diapVarA2 = diapVar;
        String str = this.b;
        Log.i(str.substring(0, Math.min(str.length(), 23)), "Running fixer!");
        dbjp dbjpVar = (dbjp) dbjs.a.createBuilder();
        dbjpVar.copyOnWrite();
        dbjs dbjsVar = (dbjs) dbjpVar.instance;
        dbjsVar.g = diapVarA2.a.a();
        dbjsVar.b |= 16;
        dbjp dbjpVar2 = (dbjp) ((dbjs) dbjpVar.build()).toBuilder();
        if (this.i == null) {
            Context context = diapVarA2.b;
            String packageName = context.getPackageName();
            String strA = ebbu.a(context);
            if (strA != null) {
                if (packageName != null && strA.startsWith(packageName)) {
                    int length = packageName.length();
                    strA = strA.length() == length ? "" : strA.substring(length + 1);
                }
                this.i = strA;
            }
        }
        int i2 = 2;
        if (!this.i.isEmpty()) {
            String str2 = this.i;
            dbjpVar2.copyOnWrite();
            dbjs dbjsVar2 = (dbjs) dbjpVar2.instance;
            str2.getClass();
            dbjsVar2.b |= 2;
            dbjsVar2.d = str2;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = null;
        try {
            diao diaoVar = new diao(diapVarA2);
            diaoVar.b(new diak(this.e.a, 2));
            diapVarA2 = diaoVar.a();
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            try {
                try {
                    try {
                        try {
                            diapVarA = diajVar.a(diapVarA2, this.d);
                        } catch (RuntimeException e) {
                            e = e;
                            diapVarA = diapVarA2;
                        }
                        try {
                            if (diapVarA.a(diajVar.a).b == 2) {
                                diao diaoVar2 = new diao(diapVarA);
                                diaoVar2.d(diajVar, 4);
                                diapVarA = diaoVar2.a();
                            }
                        } catch (RuntimeException e2) {
                            e = e2;
                            String strB = diajVar.b();
                            diai.a(e, diapVarA, strB.substring(0, Math.min(strB.length(), 23)));
                            diao diaoVar3 = new diao(diapVarA);
                            diaoVar3.d(diajVar, 6);
                            diapVarA = diaoVar3.a();
                            try {
                                ejwiVarJ = (ejwi) eork.i(ejwi.j(diapVarA)).get(-1L, TimeUnit.MILLISECONDS);
                                i = 2;
                            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                                diao diaoVar4 = new diao(diapVarA2);
                                diaoVar4.d(diajVar, 6);
                                ejwiVarJ = ejwi.j(diaoVar4.a());
                                i = 6;
                            }
                            try {
                                if (!ejwiVarJ.g()) {
                                }
                                iB2 = dbjr.b(((dbjs) dbjpVar2.instance).f);
                                if (iB2 != 0) {
                                }
                                dbjpVar2.copyOnWrite();
                                dbjs dbjsVar3 = (dbjs) dbjpVar2.instance;
                                dbjsVar3.f = dbjr.a(i2);
                                dbjsVar3.b |= 8;
                                if (executorServiceNewSingleThreadExecutor != null) {
                                }
                                if (this.h.nextFloat() < 1.0d) {
                                }
                                return new diam(this, diapVarA2);
                            } catch (Throwable th) {
                                th = th;
                                i2 = i;
                                iB = dbjr.b(((dbjs) dbjpVar2.instance).f);
                                if (iB == 0) {
                                    dbjpVar2.copyOnWrite();
                                    dbjs dbjsVar4 = (dbjs) dbjpVar2.instance;
                                    dbjsVar4.f = dbjr.a(i2);
                                    dbjsVar4.b |= 8;
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        iB = dbjr.b(((dbjs) dbjpVar2.instance).f);
                        if (iB == 0 || iB != 4) {
                            dbjpVar2.copyOnWrite();
                            dbjs dbjsVar42 = (dbjs) dbjpVar2.instance;
                            dbjsVar42.f = dbjr.a(i2);
                            dbjsVar42.b |= 8;
                        }
                        throw th;
                    }
                    try {
                        ejwiVarJ = (ejwi) eork.i(ejwi.j(diapVarA)).get(-1L, TimeUnit.MILLISECONDS);
                        i = 2;
                        if (!ejwiVarJ.g()) {
                            diapVarA2 = c((diap) ejwiVarJ.c(), diajVar, diasVar);
                            dbjt dbjtVar = diajVar.a;
                            if (diapVarA2.a(dbjtVar).b != 2) {
                                int i3 = diapVarA2.a(dbjtVar).b - 2;
                                if (i3 != 0) {
                                    if (i3 != 1) {
                                        i2 = 3;
                                        if (i3 == 3) {
                                            i2 = 4;
                                        } else if (i3 == 4) {
                                            i2 = 6;
                                        }
                                    } else {
                                        i2 = 5;
                                    }
                                }
                            } else {
                                i2 = i;
                            }
                        }
                        iB2 = dbjr.b(((dbjs) dbjpVar2.instance).f);
                        if (iB2 != 0 || iB2 != 4) {
                            dbjpVar2.copyOnWrite();
                            dbjs dbjsVar32 = (dbjs) dbjpVar2.instance;
                            dbjsVar32.f = dbjr.a(i2);
                            dbjsVar32.b |= 8;
                        }
                        if (executorServiceNewSingleThreadExecutor != null) {
                            try {
                                executorServiceNewSingleThreadExecutor.shutdownNow();
                            } catch (SecurityException e3) {
                                Log.e("App_Doctor_Fixer", "Exception shutting down executor, we may leak a thread: ".concat(e3.toString()));
                            }
                        }
                        if (this.h.nextFloat() < 1.0d) {
                            diapVarA2.c.a((dbjs) dbjpVar2.build());
                        }
                        return new diam(this, diapVarA2);
                    } catch (Throwable th3) {
                        th = th3;
                        i2 = 6;
                        iB = dbjr.b(((dbjs) dbjpVar2.instance).f);
                        if (iB == 0) {
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    if (executorServiceNewSingleThreadExecutor != null) {
                        try {
                            executorServiceNewSingleThreadExecutor.shutdownNow();
                        } catch (SecurityException e4) {
                            Log.e("App_Doctor_Fixer", "Exception shutting down executor, we may leak a thread: ".concat(e4.toString()));
                        }
                    }
                    if (this.h.nextFloat() >= 1.0d) {
                        throw th5;
                    }
                    diapVarA2.c.a((dbjs) dbjpVar2.build());
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final diap c(diap diapVar, diaj diajVar, dias diasVar) {
        long millis;
        long epochMilli = Instant.now().toEpochMilli();
        dbjt dbjtVar = diajVar.a;
        int i = diapVar.a(dbjtVar).b;
        if (i == 5) {
            millis = TimeUnit.SECONDS.toMillis(diajVar.b);
        } else {
            millis = 3600000;
        }
        long j = millis + epochMilli;
        dibq dibqVar = (dibq) dibr.a.createBuilder();
        String str = this.b;
        dibqVar.copyOnWrite();
        dibr dibrVar = (dibr) dibqVar.instance;
        str.getClass();
        dibrVar.d = str;
        dibqVar.copyOnWrite();
        ((dibr) dibqVar.instance).c = dbjtVar.a();
        dibs dibsVar = (dibs) dibt.a.createBuilder();
        dibsVar.copyOnWrite();
        dibt dibtVar = (dibt) dibsVar.instance;
        dibtVar.e = dibu.a(i);
        dibtVar.b |= 4;
        dibsVar.copyOnWrite();
        dibt dibtVar2 = (dibt) dibsVar.instance;
        dibtVar2.b |= 1;
        dibtVar2.c = epochMilli;
        dibsVar.copyOnWrite();
        dibt dibtVar3 = (dibt) dibsVar.instance;
        dibtVar3.b |= 2;
        dibtVar3.d = j;
        dibt dibtVar4 = (dibt) dibsVar.build();
        dibqVar.copyOnWrite();
        dibr dibrVar2 = (dibr) dibqVar.instance;
        dibtVar4.getClass();
        dibrVar2.e = dibtVar4;
        dibrVar2.b |= 1;
        final dibr dibrVar3 = (dibr) dibqVar.build();
        try {
            ((eooi) diasVar.a.b(new ejvr() { // from class: diar
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    dibp dibpVar = (dibp) ((dibv) obj).toBuilder();
                    int i2 = 0;
                    while (true) {
                        dibr dibrVar4 = dibrVar3;
                        if (i2 >= ((dibv) dibpVar.instance).b.size()) {
                            dibpVar.copyOnWrite();
                            dibv dibvVar = (dibv) dibpVar.instance;
                            dibrVar4.getClass();
                            dibvVar.a();
                            dibvVar.b.add(dibrVar4);
                            return (dibv) dibpVar.build();
                        }
                        if (((dibr) ((dibv) dibpVar.instance).b.get(i2)).d.equals(dibrVar4.d)) {
                            dibpVar.copyOnWrite();
                            dibv dibvVar2 = (dibv) dibpVar.instance;
                            dibrVar4.getClass();
                            dibvVar2.a();
                            dibvVar2.b.set(i2, dibrVar4);
                            return (dibv) dibpVar.build();
                        }
                        i2++;
                    }
                }
            }, diasVar.b)).q();
            diao diaoVar = new diao(diapVar);
            int i2 = ekgb.d;
            ekfw ekfwVar = new ekfw();
            ekfwVar.j(diaoVar.e);
            ekfwVar.h(dibrVar3);
            diaoVar.e = ekfwVar.g();
            return diaoVar.a();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalArgumentException("Update of recent fix data failed", e);
        }
    }
}
