package defpackage;

import com.google.android.apps.messaging.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class calr extends fcyz implements fdap {
    long a;
    Object b;
    Object c;
    Object d;
    Object e;
    boolean f;
    int g;
    final /* synthetic */ calt h;
    final /* synthetic */ Optional i;
    final /* synthetic */ cajn j;
    final /* synthetic */ String k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public calr(calt caltVar, Optional optional, cajn cajnVar, String str, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.h = caltVar;
        this.i = optional;
        this.j = cajnVar;
        this.k = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:53:0x0295) to fix multi-entry loop: BACK_EDGE: B:53:0x0295 -> B:54:0x0297 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:127:0x0297 */
    /* JADX DEBUG: Type inference failed for r15v6. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0297, code lost:
    
        if (r3 == r0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0295, code lost:
    
        if (defpackage.fctx.a == r0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x034f, code lost:
    
        if (defpackage.fdxs.c(r3, r24) != r0) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0480 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03d7 A[PHI: r2 r4 r7 r9
      0x03d7: PHI (r2v40 cakt) = (r2v37 cakt), (r2v42 cakt) binds: [B:75:0x03d5, B:6:0x0015] A[DONT_GENERATE, DONT_INLINE]
      0x03d7: PHI (r4v37 java.util.Map) = (r4v34 java.util.Map), (r4v46 java.util.Map) binds: [B:75:0x03d5, B:6:0x0015] A[DONT_GENERATE, DONT_INLINE]
      0x03d7: PHI (r7v22 cpvs) = (r7v19 cpvs), (r7v24 cpvs) binds: [B:75:0x03d5, B:6:0x0015] A[DONT_GENERATE, DONT_INLINE]
      0x03d7: PHI (r9v21 long) = (r9v19 long), (r9v22 long) binds: [B:75:0x03d5, B:6:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x047c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Closeable] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVarH;
        Object objC;
        long j;
        Throwable th;
        Throwable th2;
        cpvs cpvsVar;
        calt caltVar;
        cpvs cpvsVar2;
        boolean z;
        calt caltVar2;
        ArrayList arrayList;
        char c;
        String str;
        eieu eieuVarH2;
        Throwable th3;
        Closeable closeable;
        Object objA;
        final boolean z2;
        cpvs cpvsVar3;
        final List list;
        ?? it;
        boolean z3;
        Map map;
        cpvs cpvsVar4;
        long j2;
        Object objC2;
        Map map2;
        List list2;
        cpvs cpvsVar5;
        cakt cakrVar;
        cakt caktVar;
        calt caltVar3;
        Object objC3;
        fcyl fcylVar = fcyl.a;
        int i = 2;
        switch (this.g) {
            case 0:
                fctl.b(obj);
                calt caltVar4 = this.h;
                String str2 = this.k;
                long jA = caltVar4.d.a();
                eieuVarH = eiiy.h("listCmsItems");
                try {
                    eiju eijuVarD = caltVar4.i.d(str2);
                    this.b = eieuVarH;
                    this.a = jA;
                    this.g = 1;
                    objC = fdxs.c(eijuVarD, this);
                    if (objC != fcylVar) {
                        j = jA;
                        objC.getClass();
                        cpvsVar = (cpvs) objC;
                        fczl.a(eieuVarH, null);
                        boolean zH = fdgn.H(cpvsVar.b);
                        cqbd cqbdVarC = calt.a.c();
                        cqbdVarC.I("Loaded page from CMS");
                        caltVar = this.h;
                        cqbdVarC.A("typeName", caltVar.n);
                        cqbdVarC.y("pageLength", cpvsVar.a.size());
                        cqbdVarC.y("totalSize", cpvsVar.c);
                        cqbdVarC.B("hasNextPage", !zH);
                        cqbdVarC.r();
                        Optional optional = this.i;
                        final fdap fdapVar = new fdap() { // from class: cald
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                ((cark) obj2).a("ListCmsItems");
                                return fctx.a;
                            }
                        };
                        optional.ifPresent(new Consumer() { // from class: calm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                fdapVar.invoke(obj2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        this.b = cpvsVar;
                        this.a = j;
                        this.f = zH;
                        this.g = 2;
                        if (caltVar.k.c(cpvsVar) != fcylVar) {
                            cpvsVar2 = cpvsVar;
                            z = zH;
                            Optional optional2 = this.i;
                            final fdap fdapVar2 = new fdap() { // from class: caln
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    ((cark) obj2).a("ValidatePage");
                                    return fctx.a;
                                }
                            };
                            optional2.ifPresent(new Consumer() { // from class: calo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj2) {
                                    fdapVar2.invoke(obj2);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            caltVar2 = this.h;
                            arrayList = new ArrayList();
                            for (Object obj2 : cpvsVar2.a) {
                                if (caltVar2.j.b(obj2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            c = 0;
                            str = this.k;
                            eieuVarH2 = eiiy.h("consumeItemsAndReturnFailures");
                            try {
                                boolean z4 = str.length() != 0;
                                this.b = cpvsVar2;
                                this.c = arrayList;
                                this.d = eieuVarH2;
                                this.a = j;
                                this.f = z;
                                this.g = 3;
                                objA = caltVar2.a(arrayList, optional2, z4, this);
                                if (objA != fcylVar) {
                                    z2 = z;
                                    closeable = eieuVarH2;
                                    cpvsVar3 = cpvsVar2;
                                    list = arrayList;
                                    long j3 = j;
                                    final Map map3 = (Map) objA;
                                    fczl.a(closeable, null);
                                    Optional optional3 = this.i;
                                    final calt caltVar5 = this.h;
                                    final cajn cajnVar = this.j;
                                    final cpvs cpvsVar6 = cpvsVar3;
                                    final fdap fdapVar3 = new fdap() { // from class: calp
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj3) {
                                            cark carkVar = (cark) obj3;
                                            carkVar.a("consumeItemsAndReturnFailures result propagation");
                                            cpvs cpvsVar7 = cpvsVar6;
                                            int size = cpvsVar7.a.size();
                                            pzs pzsVar = cajnVar.c;
                                            Map map4 = map3;
                                            int size2 = list.size();
                                            int size3 = map4.size();
                                            boolean zH2 = pzsVar.h("use_foreground_service");
                                            carkVar.d = caltVar5.n;
                                            carkVar.e = size;
                                            carkVar.f = cpvsVar7.c;
                                            carkVar.g = !z2;
                                            carkVar.h = size2;
                                            carkVar.i = size3;
                                            carkVar.j = zH2;
                                            return fctx.a;
                                        }
                                    };
                                    optional3.ifPresent(new Consumer() { // from class: calq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj3) {
                                            fdapVar3.invoke(obj3);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                    cqbd cqbdVarC2 = calt.a.c();
                                    cqbdVarC2.I("Finished restoring page");
                                    cqbdVarC2.y("filteredLength", list.size());
                                    cqbdVarC2.y("failedItemsCount", map3.size());
                                    cqbdVarC2.r();
                                    it = map3.entrySet().iterator();
                                    z3 = z2;
                                    map = map3;
                                    cpvsVar4 = cpvsVar6;
                                    j2 = j3;
                                    if (!it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        Object key = entry.getKey();
                                        Exception exc = (Exception) entry.getValue();
                                        calt caltVar6 = this.h;
                                        String str3 = caltVar6.n;
                                        ((ains) caltVar6.l.b()).e(cakn.a(str3), i);
                                        cqbd cqbdVarE = calt.a.e();
                                        cqbdVarE.I(str3.concat(" item encountered a failure during restore"));
                                        bzaa bzaaVar = caltVar6.i;
                                        cqbdVarE.A("cmsId", bzaaVar.g(key));
                                        cqbdVarE.s(exc);
                                        this.b = cpvsVar4;
                                        this.c = list;
                                        this.d = map;
                                        this.e = it;
                                        this.a = j2;
                                        this.f = z3;
                                        this.g = 4;
                                        bzmu bzmuVar = new bzmu(bmqz.INITIAL_RESTORE_NON_RETRIABLE, caltVar6.m);
                                        String strG = bzaaVar.g(key);
                                        strG.getClass();
                                        bzmt bzmtVar = new bzmt(strG);
                                        bzmx[] bzmxVarArr = new bzmx[1];
                                        emcn emcnVarA = auls.a(exc);
                                        emcnVarA.getClass();
                                        bzmxVarArr[c] = new bzmv(emcnVarA);
                                        bzmi.b(bzmuVar.a);
                                        bzmo bzmoVar = caltVar6.c;
                                        Object objA2 = fdin.a(eicg.a(bzmoVar.b), new bzmk(null, bzmoVar, exc, bzmuVar, bzmtVar, bzmxVarArr), this);
                                        if (objA2 != fcyl.a) {
                                            break;
                                        }
                                        if (!it.hasNext()) {
                                            Optional optional4 = this.i;
                                            final fdap fdapVar4 = new fdap() { // from class: cale
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj3) {
                                                    ((cark) obj3).a("persistFailureToDeadLetterQueue");
                                                    return fctx.a;
                                                }
                                            };
                                            optional4.ifPresent(new Consumer() { // from class: calf
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj3) {
                                                    fdapVar4.invoke(obj3);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                            calt caltVar7 = this.h;
                                            int size = map.size();
                                            this.b = cpvsVar4;
                                            this.c = list;
                                            this.d = map;
                                            this.e = null;
                                            this.a = j2;
                                            this.f = z3;
                                            this.g = 5;
                                            if (((Boolean) cpyl.Q.e()).booleanValue() && size >= ((Number) cpyl.R.e()).intValue()) {
                                                cgeb cgebVar = (cgeb) caltVar7.f.b();
                                                emgm emgmVar = emgm.UNKNOWN_ISSUE_TYPE;
                                                Object objE = cpyl.S.e();
                                                objE.getClass();
                                                long jLongValue = ((Number) objE).longValue();
                                                String string = caltVar7.e.getResources().getString(R.string.report_cms_restore_dlq_failure_notification_message);
                                                string.getClass();
                                                objC2 = fdxs.c(cgebVar.Q(emgmVar, jLongValue, string), this);
                                                if (objC2 != fcyl.a) {
                                                    objC2 = fctx.a;
                                                }
                                            } else {
                                                objC2 = fctx.a;
                                            }
                                            if (objC2 != fcylVar) {
                                                map2 = map;
                                                list2 = list;
                                                cpvsVar5 = cpvsVar4;
                                                if (!z3) {
                                                    calt caltVar8 = this.h;
                                                    calt.a.p("Completing restore work for ".concat(caltVar8.n));
                                                    eiju eijuVarE = caltVar8.i.e(this.j.c);
                                                    eijuVarE.getClass();
                                                    this.b = cpvsVar5;
                                                    this.c = list2;
                                                    this.d = map2;
                                                    this.a = j2;
                                                    this.f = true;
                                                    this.g = 6;
                                                    break;
                                                } else {
                                                    cakrVar = new cakr(cpvsVar5.b);
                                                    this.b = cpvsVar5;
                                                    this.c = map2;
                                                    this.d = cakrVar;
                                                    this.a = j2;
                                                    this.g = 7;
                                                    if (this.h.k.b(z3, this.j, this) != fcylVar) {
                                                        caktVar = cakrVar;
                                                        final fdap fdapVar5 = new fdap() { // from class: cali
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdap
                                                            public final Object invoke(Object obj3) {
                                                                ((cark) obj3).a("delegate.onSuccess");
                                                                return fctx.a;
                                                            }
                                                        };
                                                        this.i.ifPresent(new Consumer() { // from class: calj
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Consumer
                                                            /* renamed from: accept */
                                                            public final void z(Object obj3) {
                                                                fdapVar5.invoke(obj3);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                return Consumer$CC.$default$andThen(this, consumer);
                                                            }
                                                        });
                                                        this.b = cpvsVar5;
                                                        this.c = map2;
                                                        this.d = caktVar;
                                                        this.a = j2;
                                                        this.g = 8;
                                                        calt caltVar9 = this.h;
                                                        String str4 = caltVar9.n;
                                                        String strD = cakn.d(str4);
                                                        fcsu fcsuVar = caltVar9.l;
                                                        ((ains) fcsuVar.b()).e(strD, cpvsVar5.c);
                                                        ((ains) fcsuVar.b()).e(cakn.b(str4), this.j.b);
                                                        if (fctx.a != fcylVar) {
                                                            final fdap fdapVar6 = new fdap() { // from class: calk
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.fdap
                                                                public final Object invoke(Object obj3) {
                                                                    ((cark) obj3).a("delegate.logPageMetrics");
                                                                    return fctx.a;
                                                                }
                                                            };
                                                            this.i.ifPresent(new Consumer() { // from class: call
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Consumer
                                                                /* renamed from: accept */
                                                                public final void z(Object obj3) {
                                                                    fdapVar6.invoke(obj3);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                                }
                                                            });
                                                            caltVar3 = this.h;
                                                            ((ains) caltVar3.l.b()).g(cakn.c(caltVar3.n), caltVar3.d.a() - j2);
                                                            int size2 = map2.size();
                                                            this.b = caktVar;
                                                            this.c = null;
                                                            this.d = null;
                                                            this.g = 9;
                                                            if (!caltVar3.g.a() && cpyl.a() && ((Boolean) ((cczi) cpyl.o.get()).e()).booleanValue()) {
                                                                int size3 = cpvsVar5.a.size() - size2;
                                                                int iOrdinal = caltVar3.m.ordinal();
                                                                if (iOrdinal == 2) {
                                                                    objC3 = fdxs.c(caltVar3.h.v(size3), this);
                                                                    if (objC3 != fcyl.a) {
                                                                        objC3 = fctx.a;
                                                                    }
                                                                } else if (iOrdinal == 3) {
                                                                    objC3 = fdxs.c(caltVar3.h.t(size3), this);
                                                                    if (objC3 != fcyl.a) {
                                                                        objC3 = fctx.a;
                                                                    }
                                                                } else if (iOrdinal != 4 || (objC3 = fdxs.c(caltVar3.h.u(size3), this)) != fcyl.a) {
                                                                    objC3 = fctx.a;
                                                                }
                                                                if (objC3 != fcylVar) {
                                                                }
                                                            } else {
                                                                objC3 = fctx.a;
                                                                if (objC3 != fcylVar) {
                                                                    return caktVar;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th3 = th4;
                                closeable = eieuVarH2;
                                try {
                                    throw th3;
                                } catch (Throwable th5) {
                                    fczl.a(closeable, th3);
                                    throw th5;
                                }
                            }
                        }
                    }
                    return fcylVar;
                } catch (Throwable th6) {
                    th = th6;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        fczl.a(eieuVarH, th2);
                        throw th7;
                    }
                }
            case 1:
                j = this.a;
                ?? r2 = (Closeable) this.b;
                try {
                    fctl.b(obj);
                    eieuVarH = r2;
                    objC = obj;
                    objC.getClass();
                    cpvsVar = (cpvs) objC;
                    fczl.a(eieuVarH, null);
                    boolean zH2 = fdgn.H(cpvsVar.b);
                    cqbd cqbdVarC3 = calt.a.c();
                    cqbdVarC3.I("Loaded page from CMS");
                    caltVar = this.h;
                    cqbdVarC3.A("typeName", caltVar.n);
                    cqbdVarC3.y("pageLength", cpvsVar.a.size());
                    cqbdVarC3.y("totalSize", cpvsVar.c);
                    cqbdVarC3.B("hasNextPage", !zH2);
                    cqbdVarC3.r();
                    Optional optional5 = this.i;
                    final fdap fdapVar7 = new fdap() { // from class: cald
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj22) {
                            ((cark) obj22).a("ListCmsItems");
                            return fctx.a;
                        }
                    };
                    optional5.ifPresent(new Consumer() { // from class: calm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj22) {
                            fdapVar7.invoke(obj22);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    this.b = cpvsVar;
                    this.a = j;
                    this.f = zH2;
                    this.g = 2;
                    if (caltVar.k.c(cpvsVar) != fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th8) {
                    th = th8;
                    eieuVarH = r2;
                    th2 = th;
                    throw th2;
                }
            case 2:
                z = this.f;
                j = this.a;
                cpvs cpvsVar7 = (cpvs) this.b;
                fctl.b(obj);
                cpvsVar2 = cpvsVar7;
                Optional optional22 = this.i;
                final fdap fdapVar22 = new fdap() { // from class: caln
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj22) {
                        ((cark) obj22).a("ValidatePage");
                        return fctx.a;
                    }
                };
                optional22.ifPresent(new Consumer() { // from class: calo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj22) {
                        fdapVar22.invoke(obj22);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                caltVar2 = this.h;
                arrayList = new ArrayList();
                while (r15.hasNext()) {
                }
                c = 0;
                str = this.k;
                eieuVarH2 = eiiy.h("consumeItemsAndReturnFailures");
                if (str.length() != 0) {
                }
                this.b = cpvsVar2;
                this.c = arrayList;
                this.d = eieuVarH2;
                this.a = j;
                this.f = z;
                this.g = 3;
                objA = caltVar2.a(arrayList, optional22, z4, this);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 3:
                boolean z5 = this.f;
                j = this.a;
                closeable = (Closeable) this.d;
                List list3 = (List) this.c;
                cpvs cpvsVar8 = (cpvs) this.b;
                try {
                    fctl.b(obj);
                    z2 = z5;
                    cpvsVar3 = cpvsVar8;
                    list = list3;
                    objA = obj;
                    c = 0;
                    long j32 = j;
                    final Map map32 = (Map) objA;
                    fczl.a(closeable, null);
                    Optional optional32 = this.i;
                    final calt caltVar52 = this.h;
                    final cajn cajnVar2 = this.j;
                    final cpvs cpvsVar62 = cpvsVar3;
                    final fdap fdapVar32 = new fdap() { // from class: calp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            cark carkVar = (cark) obj3;
                            carkVar.a("consumeItemsAndReturnFailures result propagation");
                            cpvs cpvsVar72 = cpvsVar62;
                            int size4 = cpvsVar72.a.size();
                            pzs pzsVar = cajnVar2.c;
                            Map map4 = map32;
                            int size22 = list.size();
                            int size32 = map4.size();
                            boolean zH22 = pzsVar.h("use_foreground_service");
                            carkVar.d = caltVar52.n;
                            carkVar.e = size4;
                            carkVar.f = cpvsVar72.c;
                            carkVar.g = !z2;
                            carkVar.h = size22;
                            carkVar.i = size32;
                            carkVar.j = zH22;
                            return fctx.a;
                        }
                    };
                    optional32.ifPresent(new Consumer() { // from class: calq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            fdapVar32.invoke(obj3);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    cqbd cqbdVarC22 = calt.a.c();
                    cqbdVarC22.I("Finished restoring page");
                    cqbdVarC22.y("filteredLength", list.size());
                    cqbdVarC22.y("failedItemsCount", map32.size());
                    cqbdVarC22.r();
                    it = map32.entrySet().iterator();
                    z3 = z2;
                    map = map32;
                    cpvsVar4 = cpvsVar62;
                    j2 = j32;
                    if (!it.hasNext()) {
                    }
                    return fcylVar;
                } catch (Throwable th9) {
                    th3 = th9;
                    throw th3;
                }
            case 4:
                z3 = this.f;
                j2 = this.a;
                it = this.e;
                map = (Map) this.d;
                list = (List) this.c;
                cpvsVar4 = (cpvs) this.b;
                fctl.b(obj);
                c = 0;
                i = 2;
                it = it;
                if (!it.hasNext()) {
                }
                return fcylVar;
            case 5:
                z3 = this.f;
                j2 = this.a;
                map2 = (Map) this.d;
                list2 = (List) this.c;
                cpvs cpvsVar9 = (cpvs) this.b;
                fctl.b(obj);
                cpvsVar5 = cpvsVar9;
                if (!z3) {
                }
                break;
            case 6:
                z3 = this.f;
                j2 = this.a;
                map2 = (Map) this.d;
                cpvsVar5 = (cpvs) this.b;
                fctl.b(obj);
                calt.a.p("Finished completing restore work for ".concat(this.h.n));
                final fdap fdapVar8 = new fdap() { // from class: calg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        ((cark) obj3).a("workerAdapter.onAllItemsRestored");
                        return fctx.a;
                    }
                };
                this.i.ifPresent(new Consumer() { // from class: calh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj3) {
                        fdapVar8.invoke(obj3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                cakrVar = cakp.a;
                this.b = cpvsVar5;
                this.c = map2;
                this.d = cakrVar;
                this.a = j2;
                this.g = 7;
                if (this.h.k.b(z3, this.j, this) != fcylVar) {
                }
                return fcylVar;
            case 7:
                j2 = this.a;
                caktVar = (cakt) this.d;
                map2 = (Map) this.c;
                cpvsVar5 = (cpvs) this.b;
                fctl.b(obj);
                final fdap fdapVar52 = new fdap() { // from class: cali
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        ((cark) obj3).a("delegate.onSuccess");
                        return fctx.a;
                    }
                };
                this.i.ifPresent(new Consumer() { // from class: calj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj3) {
                        fdapVar52.invoke(obj3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                this.b = cpvsVar5;
                this.c = map2;
                this.d = caktVar;
                this.a = j2;
                this.g = 8;
                calt caltVar92 = this.h;
                String str42 = caltVar92.n;
                String strD2 = cakn.d(str42);
                fcsu fcsuVar2 = caltVar92.l;
                ((ains) fcsuVar2.b()).e(strD2, cpvsVar5.c);
                ((ains) fcsuVar2.b()).e(cakn.b(str42), this.j.b);
                if (fctx.a != fcylVar) {
                }
                return fcylVar;
            case 8:
                j2 = this.a;
                caktVar = (cakt) this.d;
                map2 = (Map) this.c;
                cpvsVar5 = (cpvs) this.b;
                fctl.b(obj);
                final fdap fdapVar62 = new fdap() { // from class: calk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        ((cark) obj3).a("delegate.logPageMetrics");
                        return fctx.a;
                    }
                };
                this.i.ifPresent(new Consumer() { // from class: call
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj3) {
                        fdapVar62.invoke(obj3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                caltVar3 = this.h;
                ((ains) caltVar3.l.b()).g(cakn.c(caltVar3.n), caltVar3.d.a() - j2);
                int size22 = map2.size();
                this.b = caktVar;
                this.c = null;
                this.d = null;
                this.g = 9;
                if (!caltVar3.g.a()) {
                    objC3 = fctx.a;
                    if (objC3 != fcylVar) {
                    }
                    break;
                }
                return fcylVar;
            default:
                cakt caktVar2 = (cakt) this.b;
                fctl.b(obj);
                return caktVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new calr(this.h, this.i, this.j, this.k, (fcxy) obj).b(fctx.a);
    }
}
