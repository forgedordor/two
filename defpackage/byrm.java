package defpackage;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.Status;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byrm implements bypt {
    public static final eksp a = eksp.c("BugleCms");
    public static final eksp b = eksp.c("BugleCmsCall");
    public static final cqce c = cqce.g("BugleCmsFolsom", "CmsKeyHandler");
    public final auso d;
    public final cpmc e;
    public final fcsu f;
    public final cpoc g;
    public final eosc h;
    public final eosc i;
    private final aurx j;
    private final dqsn k;
    private final cpor l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byrm(auso ausoVar, aurx aurxVar, fcsu fcsuVar, cpmc cpmcVar, cpoc cpocVar, cpor cporVar, dqsn dqsnVar, eosc eoscVar, eosc eoscVar2) {
        this.d = ausoVar;
        this.j = aurxVar;
        this.e = cpmcVar;
        this.k = dqsnVar;
        this.f = fcsuVar;
        this.g = cpocVar;
        this.l = cporVar;
        this.h = eoscVar;
        this.i = eoscVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(int i) {
        return (i & 16) == 16;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bypt
    public final eiju a(ekgb ekgbVar, Optional optional) {
        return eijx.d(new UnsupportedOperationException());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bypt
    public final eiju b(String str, String str2, int i, boolean z) {
        ejwl.b(!z, "processSingleItem get called from initial backup flow.");
        if (((Boolean) ((cczi) cpyl.X.get()).e()).booleanValue()) {
            if (i == 24) {
                throw new byri();
            }
            if (i == 2) {
                throw new byrj();
            }
            if (i == 20 || i == 48) {
                return eijx.e(new byqs());
            }
            throw new byrl();
        }
        if (i == 20) {
            throw new byrh();
        }
        if (i == 24) {
            throw new byri();
        }
        if (i == 48) {
            throw new byrg();
        }
        if (i == 2) {
            throw new byrj();
        }
        throw new byrl();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017f  */
    @Override // defpackage.bypt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c(final String str, final String str2, final int i) throws NumberFormatException {
        int i2;
        ekgb ekgbVarG;
        final Optional optionalEmpty;
        eiju eijuVarI;
        if ((i & 2) == 2) {
            ekrw ekrwVarN = a.n();
            ekrwVarN.X(bzmz.e, str2);
            ((eksl) ekrwVarN.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "delete", 354, "CmsKeyHandler.java")).q("Attempting to delete key");
            return this.e.g(str2, true).h(new ejvr() { // from class: byrb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ekrw ekrwVarN2 = byrm.a.n();
                    ekrwVarN2.X(bzmz.d, str);
                    ekrwVarN2.X(bzmz.c, str2);
                    ekrwVarN2.X(bzmz.p, Integer.valueOf(i));
                    ((eksl) ekrwVarN2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "process", 168, "CmsKeyHandler.java")).q("CMS Key successfully deleted.");
                    return true;
                }
            }, this.h);
        }
        final int iD = byrx.d(i);
        final int i3 = Integer.parseInt(str2);
        String[] strArr = bncb.a;
        final bnca bncaVar = new bnca();
        bncaVar.c(i3);
        bncaVar.e(iD);
        this.k.d("CmsKeyHandler#setCorrelationIdIfNotExists", new Runnable() { // from class: byrf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                eksp ekspVar = byrm.a;
                bnbw bnbwVarA = bncb.a();
                bnbwVarA.A("setCorrelationIdIfNotExists1");
                bnca bncaVar2 = bncaVar;
                bnbwVarA.d(bncaVar2);
                bnbh bnbhVar = (bnbh) bnbwVarA.b().p();
                String str3 = str2;
                String str4 = str;
                int i4 = i3;
                int i5 = iD;
                try {
                    if (bnbhVar.moveToFirst() && TextUtils.isEmpty(bnbhVar.c())) {
                        String str5 = "cms:" + String.valueOf(UUID.randomUUID()) + i4 + i5;
                        bnby bnbyVar = new bnby();
                        bnbyVar.ap("setCorrelationIdIfNotExists2");
                        bnbyVar.af(new bnbz(bncaVar2));
                        bnbyVar.c(str5);
                        boolean z = bnbyVar.b().e() == 1;
                        Locale locale = Locale.US;
                        Integer numValueOf = Integer.valueOf(i4);
                        Integer numValueOf2 = Integer.valueOf(i5);
                        ejwl.b(z, String.format(locale, "Failed to create cms correlation id for CMS table. Key index = %d, Key type = %d", numValueOf, numValueOf2));
                        eksl ekslVar = (eksl) byrm.a.h();
                        ekslVar.X(bzmz.c, str3);
                        ekslVar.X(bzmz.d, str4);
                        ekslVar.X(bzmz.q, numValueOf);
                        ekslVar.X(bzmz.r, numValueOf2);
                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "setCorrelationIdIfNotExists", 270, "CmsKeyHandler.java")).q("Created correlation id for CMS table entry");
                    }
                    bnbhVar.close();
                } catch (Throwable th) {
                    try {
                        bnbhVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        });
        ecem.b();
        eksp ekspVar = a;
        ekrw ekrwVarN2 = ekspVar.n();
        ekrz ekrzVar = bzmz.c;
        ekrwVarN2.X(ekrzVar, str2);
        ekrz ekrzVar2 = bzmz.p;
        Integer numValueOf = Integer.valueOf(i);
        ekrwVarN2.X(ekrzVar2, numValueOf);
        ((eksl) ekrwVarN2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "build", 280, "CmsKeyHandler.java")).q("build");
        int iD2 = byrx.d(i);
        if (iD2 == 0) {
            eksl ekslVar = (eksl) ekspVar.j();
            ekslVar.X(ekrzVar, str2);
            ekslVar.X(ekrzVar2, numValueOf);
            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "build", 287, "CmsKeyHandler.java")).q("Key cannot be backed up. Unknown key type.");
            eijuVarI = eijx.e(null);
        } else {
            ecem.b();
            int i4 = ekgb.d;
            ekfw ekfwVar = new ekfw();
            if (iD2 != 1) {
                i2 = 3;
                if (iD2 == 3) {
                }
                ekgbVarG = ekfwVar.g();
                if (ekgbVarG.isEmpty()) {
                    throw new cpyx("Missing backup key dependency\n", ekgbVarG);
                }
                try {
                    optionalEmpty = Optional.ofNullable(((cpqk) this.l.a.b()).b(Integer.parseInt(str2), iD2));
                } catch (NumberFormatException unused) {
                    optionalEmpty = Optional.empty();
                }
                if (optionalEmpty.isEmpty()) {
                    eksl ekslVar2 = (eksl) a.j();
                    ekslVar2.X(bzmz.c, str2);
                    ekslVar2.X(bzmz.p, Integer.valueOf(i));
                    ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "build", 304, "CmsKeyHandler.java")).q("Key is not present in BugleDB.");
                    eijuVarI = eijx.e(null);
                } else {
                    eijuVarI = (cpyl.a() && iD2 == 2) ? this.j.h().i(new eooz() { // from class: byqy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            boolean zEquals = aumj.ENCRYPTION_STATUS_ENCRYPTED.equals((aumj) obj);
                            final byrm byrmVar = this.a;
                            final Optional optional = optionalEmpty;
                            if (zEquals) {
                                return byrmVar.d.a().h(new ejvr() { // from class: byre
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        Optional optional2 = optional;
                                        List list = (List) obj2;
                                        boolean zIsEmpty = TextUtils.isEmpty(((bnar) optional2.get()).p());
                                        byrm byrmVar2 = byrmVar;
                                        if (zIsEmpty) {
                                            byrm.c.p("Creating CMS server BACKUP_KEY to be Folsom encrypted...");
                                            return byrmVar2.g.b((bnar) optional2.get(), ekgb.n(list));
                                        }
                                        byrm.c.p("Updating CMS server BACKUP_KEY to be Folsom encrypted...");
                                        return byrmVar2.g.d((bnar) optional2.get(), ekgb.n(list));
                                    }
                                }, byrmVar.h);
                            }
                            if (!cpyl.a() || TextUtils.isEmpty(((bnar) optional.get()).p())) {
                                byrm.c.p("Creating CMS server BACKUP_KEY without Folsom encryption.");
                                return eijx.e(byrmVar.g.a((bnar) optional.get()));
                            }
                            byrm.c.p("Updating CMS server BACKUP_KEY without Folsom encryption...");
                            return eijx.e(byrmVar.g.c((bnar) optional.get()));
                        }
                    }, this.h) : eijx.e(this.g.a((bnar) optionalEmpty.get()));
                }
            } else {
                i2 = iD2;
            }
            bnbw bnbwVarA = bncb.a();
            bnbwVarA.A("CmsCipherKeyFetcher#getMissingDependencies");
            bnbwVarA.e(new Function() { // from class: cpoq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bnca bncaVar2 = (bnca) obj;
                    bncaVar2.e(2);
                    return bncaVar2;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarZ = bnbwVarA.b().z();
            if (ekgbVarZ.isEmpty()) {
                throw new IllegalStateException(a.g(i2, "Backup key does not exist in db when backup key of keyType:"));
            }
            bnar bnarVar = (bnar) ekgbVarZ.get(0);
            String strP = bnarVar.p();
            int iK = bnarVar.k();
            if (TextUtils.isEmpty(strP)) {
                ekfwVar.h(new cpyp(String.valueOf(iK), 4));
            }
            ekgbVarG = ekfwVar.g();
            if (ekgbVarG.isEmpty()) {
            }
        }
        return eijuVarI.i(new eooz() { // from class: byrc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                eiju eijuVarD;
                final String str3 = str;
                final String str4 = str2;
                eqnd eqndVar = (eqnd) obj;
                final int i5 = i;
                if (eqndVar == null) {
                    ekrw ekrwVarN3 = byrm.a.n();
                    ekrwVarN3.X(bzmz.c, str4);
                    ekrwVarN3.X(bzmz.d, str3);
                    ekrwVarN3.X(bzmz.p, Integer.valueOf(i5));
                    ((eksl) ekrwVarN3.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "process", 185, "CmsKeyHandler.java")).q("CmsKey not found. Skip.");
                    return eijx.e(true);
                }
                final byrm byrmVar = this.a;
                if (byrm.d(i5)) {
                    if (!cpyl.a()) {
                        ejwl.b(eqndVar.c.isEmpty(), "Trying to recreate an existing Cms Key Object");
                    } else if (!eqndVar.h.contains("backup_key") && !eqndVar.h.contains("encrypted_backup_key")) {
                        ejwl.b(eqndVar.c.isEmpty(), "Trying to recreate an existing Cms Key Object");
                    }
                    eksl ekslVar3 = (eksl) byrm.b.h();
                    ekslVar3.X(bzmz.a, "Encryption Key");
                    ekslVar3.X(bzmz.b, true != eqndVar.c.isEmpty() ? "Update" : "Create");
                    ekslVar3.X(bzmz.e, eqndVar.c);
                    ekslVar3.X(bzmz.c, str4);
                    ekslVar3.X(bzmz.p, Integer.valueOf(i5));
                    ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "callCmsForKeyObject", 385, "CmsKeyHandler.java")).o();
                    if (eqndVar.c.isEmpty()) {
                        eijuVarD = byrmVar.e.f(eqndVar, true);
                    } else {
                        cpmc cpmcVar = byrmVar.e;
                        evrv evrvVar = (evrv) evrw.a.createBuilder();
                        evrvVar.a("labels");
                        evrvVar.a("payload");
                        evrw evrwVar = (evrw) evrvVar.build();
                        eqmh eqmhVar = (eqmh) eqmi.a.createBuilder();
                        eqmhVar.copyOnWrite();
                        ((eqmi) eqmhVar.instance).d = true;
                        eqmhVar.copyOnWrite();
                        ((eqmi) eqmhVar.instance).e = true;
                        eijuVarD = cpmcVar.ak(eqndVar, evrwVar, (eqmi) eqmhVar.build());
                    }
                } else {
                    ekrw ekrwVarN4 = byrm.b.n();
                    ekrwVarN4.X(bzmz.a, "Encryption Key");
                    ekrwVarN4.X(bzmz.b, "Unidentified");
                    ekrwVarN4.X(bzmz.e, eqndVar.c);
                    ekrwVarN4.X(bzmz.c, str4);
                    ekrz ekrzVar3 = bzmz.p;
                    Integer numValueOf2 = Integer.valueOf(i5);
                    ekrwVarN4.X(ekrzVar3, numValueOf2);
                    ((eksl) ekrwVarN4.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "callCmsForKeyObject", 405, "CmsKeyHandler.java")).q("Key update trigger is not expected");
                    eijuVarD = eijx.d(new byps(String.format("Flag %s does not indicate a create operation for entityType=%s", numValueOf2, "Encryption Key")));
                }
                ejvr ejvrVar = new ejvr() { // from class: byqz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        String str5 = str3;
                        String str6 = str4;
                        eqnd eqndVar2 = (eqnd) obj2;
                        int i6 = i5;
                        int iD3 = byrx.d(i6);
                        if (iD3 == 0) {
                            eksl ekslVar4 = (eksl) byrm.a.j();
                            ekslVar4.X(bzmz.c, str6);
                            ekslVar4.X(bzmz.d, str5);
                            ekslVar4.X(bzmz.e, eqndVar2 != null ? eqndVar2.c : "");
                            ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "executeSuccess", 423, "CmsKeyHandler.java")).q("Key type not known.");
                        }
                        eksp ekspVar2 = byrm.a;
                        ekrw ekrwVarO = ekspVar2.o();
                        ekrz ekrzVar4 = bzmz.c;
                        ekrwVarO.X(ekrzVar4, str6);
                        ekrz ekrzVar5 = bzmz.d;
                        ekrwVarO.X(ekrzVar5, str5);
                        ekrz ekrzVar6 = bzmz.e;
                        String str7 = eqndVar2 != null ? eqndVar2.c : "";
                        byrm byrmVar2 = byrmVar;
                        boolean zD = byrm.d(i6);
                        ekrwVarO.X(ekrzVar6, str7);
                        ((eksl) ekrwVarO.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "executeSuccess", 431, "CmsKeyHandler.java")).q("Processed CMS key backup");
                        if (!zD || eqndVar2 == null || ((cpqk) byrmVar2.f.b()).a(Integer.parseInt(str6), iD3, eqndVar2.c) != 0) {
                            return true;
                        }
                        eksl ekslVar5 = (eksl) ekspVar2.j();
                        ekslVar5.X(ekrzVar4, str6);
                        ekslVar5.X(ekrzVar5, str5);
                        ekslVar5.X(bzmz.p, Integer.valueOf(i6));
                        ekslVar5.X(bzmz.s, true);
                        ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "executeSuccess", 444, "CmsKeyHandler.java")).q("CmsKeyBackup: Failed to save the cmsId to the db");
                        throw new byrk();
                    }
                };
                eosc eoscVar = byrmVar.i;
                return eijuVarD.h(ejvrVar, eoscVar).f(Throwable.class, new eooz() { // from class: byra
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) throws NumberFormatException {
                        eiju eijuVarE;
                        Throwable th = (Throwable) obj2;
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!Status.c(th).getCode().equals(Status.h.getCode())) {
                            return eijx.d(th);
                        }
                        int i6 = i5;
                        String str5 = str4;
                        final int i7 = Integer.parseInt(str5);
                        eksl ekslVar4 = (eksl) byrm.a.h();
                        ekslVar4.X(bzmz.c, str5);
                        ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "process", 211, "CmsKeyHandler.java")).q("Recovering from ALREADY_EXISTS error for CMS encryption key");
                        bnbw bnbwVarA2 = bncb.a();
                        bnbwVarA2.A("associateAlreadyExistCmsKeyObject");
                        final int iD3 = byrx.d(i6);
                        bnbwVarA2.e(new Function() { // from class: byqw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                bnca bncaVar2 = (bnca) obj3;
                                eksp ekspVar2 = byrm.a;
                                bncaVar2.c(i7);
                                bncaVar2.e(iD3);
                                return bncaVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bnbh bnbhVar = (bnbh) bnbwVarA2.b().p();
                        try {
                            boolean zMoveToFirst = bnbhVar.moveToFirst();
                            final byrm byrmVar2 = byrmVar;
                            if (zMoveToFirst) {
                                String strC = bnbhVar.c();
                                strC.getClass();
                                eijuVarE = byrmVar2.e.r(strC).h(new ejvr() { // from class: byqx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj3) {
                                        cpqk cpqkVar = (cpqk) byrmVar2.f.b();
                                        String str6 = ((eqnd) obj3).c;
                                        int i8 = i7;
                                        int i9 = iD3;
                                        cpqkVar.a(i8, i9, str6);
                                        eksl ekslVar5 = (eksl) byrm.a.h();
                                        ekslVar5.X(bzmz.q, Integer.valueOf(i8));
                                        ekslVar5.X(bzmz.r, Integer.valueOf(i9));
                                        ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsKeyHandler", "associateAlreadyExistCmsKeyObject", 492, "CmsKeyHandler.java")).q("Successfully associated existing CMS key object");
                                        return null;
                                    }
                                }, byrmVar2.i);
                                bnbhVar.close();
                            } else {
                                bnbhVar.close();
                                eijuVarE = eijx.e(null);
                            }
                            return eijuVarE.h(new ejvr() { // from class: byrd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    eksp ekspVar2 = byrm.a;
                                    return true;
                                }
                            }, byrmVar2.h);
                        } catch (Throwable th2) {
                            try {
                                bnbhVar.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                }, eoscVar);
            }
        }, this.h);
    }
}
