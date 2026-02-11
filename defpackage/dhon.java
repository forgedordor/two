package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhon extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ dhop h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhon(dhop dhopVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = dhopVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dhon) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:121:0x0173 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:129:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x0112 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00e1: MOVE (r10 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:226), block:B:50:0x00e1 */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf A[Catch: all -> 0x00e0, TRY_ENTER, TryCatch #1 {all -> 0x00e0, blocks: (B:43:0x00bf, B:45:0x00cd, B:47:0x00d4, B:46:0x00d2, B:48:0x00df, B:23:0x0061, B:24:0x0064), top: B:118:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c A[Catch: all -> 0x023c, TRY_LEAVE, TryCatch #15 {all -> 0x023c, blocks: (B:79:0x0189, B:81:0x018d, B:82:0x0195, B:68:0x0135, B:70:0x013c, B:73:0x0142, B:75:0x016a, B:76:0x016d, B:77:0x0173), top: B:136:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0142 A[Catch: all -> 0x023c, TRY_ENTER, TryCatch #15 {all -> 0x023c, blocks: (B:79:0x0189, B:81:0x018d, B:82:0x0195, B:68:0x0135, B:70:0x013c, B:73:0x0142, B:75:0x016a, B:76:0x016d, B:77:0x0173), top: B:136:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c1 A[Catch: all -> 0x0112, TRY_ENTER, TryCatch #9 {all -> 0x0112, blocks: (B:11:0x002c, B:33:0x00a9, B:88:0x01c1, B:90:0x01cf, B:92:0x01d6, B:91:0x01d4, B:27:0x007f, B:29:0x0083, B:30:0x008b, B:52:0x00f2, B:85:0x01b6, B:103:0x021a, B:105:0x0228, B:107:0x022f, B:106:0x022d, B:108:0x023a, B:109:0x023b, B:58:0x0108), top: B:123:0x0011 }] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [dhuh] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17, types: [dhuh, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v27 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        feav feavVar;
        dhop dhopVar;
        dhuh dhuhVarA;
        Object objC;
        Object objA;
        Object obj2;
        dhuh dhuhVar;
        Object obj3;
        Object objA2;
        feav feavVar2;
        dhvz dhvzVar;
        Object obj4;
        Object obj5;
        dhuh dhuhVar2;
        dhuh dhuhVar3;
        dhuh dhuhVar4;
        dhvz dhvzVar2;
        feav feavVar3;
        dhuh dhuhVar5;
        dhuh dhuhVar6;
        Object obj6;
        Object obj7;
        Object obj8;
        Object objA3;
        ?? r9;
        Object obj9;
        Object objA4;
        ?? r8;
        Object obj10;
        ?? r82;
        ?? r10;
        fcyl fcylVar = fcyl.a;
        int i = this.g;
        ?? r102 = 2;
        dhvz dhvzVar3 = null;
        try {
            try {
                if (i == 0) {
                    fctl.b(obj);
                    dhop dhopVar2 = this.h;
                    feav feavVar4 = dhopVar2.g;
                    this.a = feavVar4;
                    this.b = dhopVar2;
                    this.g = 1;
                    Object objB = feavVar4.b(this);
                    dhopVar = dhopVar2;
                    feavVar = feavVar4;
                    if (objB != fcylVar) {
                        if (dhopVar.f == null) {
                        }
                    }
                    return fcylVar;
                }
                if (i != 1) {
                    if (i == 2) {
                        obj3 = (ejxm) this.d;
                        ?? r4 = this.c;
                        ?? r3 = this.b;
                        ?? r103 = this.a;
                        try {
                            fctl.b(obj);
                            objC = obj3;
                            dhopVar = r3;
                            feavVar = r103;
                            objA = obj;
                            dhuhVarA = r4;
                            dhvz dhvzVar4 = (dhvz) objA;
                            if (dhuhVarA != null) {
                                try {
                                    dhuhVarA.f(dhopVar.b, 4);
                                } catch (dhvf e) {
                                    e = e;
                                    obj2 = dhopVar;
                                    obj3 = objC;
                                    dhvzVar3 = dhvzVar4;
                                    dhuhVar2 = dhuhVarA;
                                }
                            }
                            dhwt dhwtVar = dhopVar.c;
                            this.a = feavVar;
                            this.b = dhopVar;
                            this.c = dhuhVarA;
                            this.d = dhvzVar4;
                            this.e = objC;
                            this.f = dhopVar;
                            this.g = 3;
                            objA2 = dhwtVar.a(dhvzVar4, this);
                            if (objA2 != fcylVar) {
                                feavVar2 = feavVar;
                                dhvzVar = dhvzVar4;
                                obj4 = dhopVar;
                                obj3 = objC;
                                obj5 = obj4;
                                dhuhVar3 = dhuhVarA;
                                dhuhVar4 = dhuhVar3;
                                ((dhop) obj4).f = (dhwy) objA2;
                                dhvzVar2 = dhvzVar;
                                dhuhVar5 = dhuhVar4;
                                feavVar3 = feavVar2;
                                dhuhVar6 = dhuhVar5;
                                if (dhuhVar6 != null) {
                                }
                                feavVar3.d();
                                ((ekrd) dhop.a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi$initialize$2", "invokeSuspend", 172, "MoiraiApi.kt")).A("Moirai API v %s Initialized for client %s", 757365213L, this.h.b);
                                return fctx.a;
                            }
                            return fcylVar;
                        } catch (dhvf e2) {
                            e = e2;
                            obj2 = r3;
                            dhuhVar2 = r4;
                        }
                    } else if (i != 3) {
                        try {
                            try {
                                if (i == 4) {
                                    obj3 = this.e;
                                    dhvzVar2 = (dhvz) this.d;
                                    Object obj11 = this.c;
                                    obj7 = this.b;
                                    Object obj12 = this.a;
                                    fctl.b(obj);
                                    try {
                                        dhpu dhpuVar = ((dhop) obj7).e;
                                        this.a = obj12;
                                        this.b = obj7;
                                        this.c = obj11;
                                        this.d = dhvzVar2;
                                        this.e = obj3;
                                        this.f = null;
                                        this.g = 5;
                                        objA3 = fdjy.a(new dhrg(1 == ((true ? 1 : 0) & ((2 & 1) ^ 1)), (dhrh) dhpuVar, null), this);
                                        if (objA3 != fcylVar) {
                                            r9 = obj11;
                                            obj9 = obj12;
                                        }
                                        return fcylVar;
                                    } catch (dhvf e3) {
                                        e = e3;
                                        obj8 = obj11;
                                        obj5 = obj7;
                                        r82 = obj8;
                                        if (r82 != 0) {
                                        }
                                        throw e;
                                    }
                                }
                                if (i != 5) {
                                    obj10 = this.f;
                                    obj3 = this.e;
                                    dhvzVar2 = (dhvz) this.d;
                                    r8 = this.c;
                                    obj5 = this.b;
                                    r10 = this.a;
                                    try {
                                        fctl.b(obj);
                                        objA4 = obj;
                                        r8 = r8;
                                        r10 = r10;
                                        ((dhop) obj10).f = (dhwy) objA4;
                                        dhuhVar5 = r8;
                                        feavVar3 = r10;
                                        dhuhVar6 = dhuhVar5;
                                        if (dhuhVar6 != null) {
                                            dhnv dhnvVar = ((dhop) obj5).b;
                                            long jA = ((ejxm) obj3).a(TimeUnit.MILLISECONDS);
                                            evqs evqsVarA = dhvzVar2 != null ? dhvzVar2.a() : evqs.b;
                                            evqsVarA.getClass();
                                            dhuhVar6.e(dhnvVar, jA, evqsVarA, 1, 2);
                                        }
                                        feavVar3.d();
                                        ((ekrd) dhop.a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi$initialize$2", "invokeSuspend", 172, "MoiraiApi.kt")).A("Moirai API v %s Initialized for client %s", 757365213L, this.h.b);
                                        return fctx.a;
                                    } catch (dhvf e4) {
                                        e = e4;
                                        r82 = r8;
                                        if (r82 != 0) {
                                        }
                                        throw e;
                                    }
                                }
                                obj3 = this.e;
                                dhvzVar2 = (dhvz) this.d;
                                Object obj13 = this.c;
                                Object obj14 = this.b;
                                Object obj15 = this.a;
                                try {
                                    fctl.b(obj);
                                    objA3 = obj;
                                    obj7 = obj14;
                                    obj9 = obj15;
                                    r9 = obj13;
                                } catch (dhvf e5) {
                                    e = e5;
                                    r82 = obj13;
                                    obj5 = obj14;
                                    if (r82 != 0) {
                                    }
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    r102 = obj15;
                                    r102.d();
                                    throw th;
                                }
                                dhvz dhvzVar5 = (dhvz) objA3;
                                if (r9 != 0) {
                                    try {
                                        r9.f(((dhop) obj7).b, 5);
                                    } catch (dhvf e6) {
                                        e = e6;
                                        dhvzVar2 = dhvzVar5;
                                        obj8 = r9;
                                        obj5 = obj7;
                                        r82 = obj8;
                                        if (r82 != 0) {
                                            dhnv dhnvVar2 = ((dhop) obj5).b;
                                            long jA2 = ((ejxm) obj3).a(TimeUnit.MILLISECONDS);
                                            evqs evqsVarA2 = dhvzVar2 != null ? dhvzVar2.a() : evqs.b;
                                            evqsVarA2.getClass();
                                            r82.e(dhnvVar2, jA2, evqsVarA2, e.c, e.d);
                                        }
                                        throw e;
                                    }
                                }
                                dhwt dhwtVar2 = ((dhop) obj7).c;
                                this.a = obj9;
                                this.b = obj7;
                                this.c = r9;
                                this.d = dhvzVar5;
                                this.e = obj3;
                                this.f = obj7;
                                this.g = 6;
                                objA4 = dhwtVar2.a(dhvzVar5, this);
                                if (objA4 != fcylVar) {
                                    dhvzVar2 = dhvzVar5;
                                    r8 = r9;
                                    obj10 = obj7;
                                    obj5 = obj10;
                                    r10 = obj9;
                                    ((dhop) obj10).f = (dhwy) objA4;
                                    dhuhVar5 = r8;
                                    feavVar3 = r10;
                                    dhuhVar6 = dhuhVar5;
                                    if (dhuhVar6 != null) {
                                    }
                                    feavVar3.d();
                                    ((ekrd) dhop.a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi$initialize$2", "invokeSuspend", 172, "MoiraiApi.kt")).A("Moirai API v %s Initialized for client %s", 757365213L, this.h.b);
                                    return fctx.a;
                                }
                                return fcylVar;
                            } catch (dhvf e7) {
                                e = e7;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r102 = obj6;
                        }
                    } else {
                        obj4 = this.f;
                        obj3 = this.e;
                        dhvzVar = (dhvz) this.d;
                        ?? r42 = this.c;
                        obj2 = this.b;
                        ?? r104 = this.a;
                        try {
                            fctl.b(obj);
                            obj5 = obj2;
                            objA2 = obj;
                            dhuhVar3 = r42;
                            feavVar2 = r104;
                            dhuhVar4 = dhuhVar3;
                            try {
                                ((dhop) obj4).f = (dhwy) objA2;
                                dhvzVar2 = dhvzVar;
                                dhuhVar5 = dhuhVar4;
                                feavVar3 = feavVar2;
                                dhuhVar6 = dhuhVar5;
                                if (dhuhVar6 != null) {
                                }
                                feavVar3.d();
                                ((ekrd) dhop.a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi$initialize$2", "invokeSuspend", 172, "MoiraiApi.kt")).A("Moirai API v %s Initialized for client %s", 757365213L, this.h.b);
                                return fctx.a;
                            } catch (dhvf e8) {
                                e = e8;
                                dhvzVar3 = dhvzVar;
                                dhuhVar = dhuhVar4;
                                obj2 = obj5;
                            }
                        } catch (dhvf e9) {
                            e = e9;
                            dhvzVar3 = dhvzVar;
                            dhuhVar2 = r42;
                        }
                    }
                    dhuhVar = dhuhVar2;
                    if (dhuhVar != null) {
                        dhnv dhnvVar3 = ((dhop) obj2).b;
                        long jA3 = ((ejxm) obj3).a(TimeUnit.MILLISECONDS);
                        evqs evqsVarA3 = dhvzVar3 != null ? dhvzVar3.a() : evqs.b;
                        evqsVarA3.getClass();
                        dhuhVar.e(dhnvVar3, jA3, evqsVarA3, e.c, e.d);
                    }
                    throw e;
                }
                ?? r2 = this.b;
                ?? r32 = this.a;
                fctl.b(obj);
                dhopVar = r2;
                feavVar = r32;
                try {
                    if (dhopVar.f == null) {
                        fctx fctxVar = fctx.a;
                        feavVar.d();
                        return fctxVar;
                    }
                    ekrd ekrdVar = (ekrd) dhop.a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi$initialize$2", "invokeSuspend", 105, "MoiraiApi.kt");
                    dhnv dhnvVar4 = dhopVar.b;
                    ekrdVar.A("Moirai API v %s started initialization for client %s", 757365213L, dhnvVar4);
                    dhuhVarA = dhopVar.d.a(dhnvVar4.b);
                    if (dhuhVarA != null) {
                        dhuhVarA.f(dhnvVar4, 2);
                    }
                    objC = ejxm.c(ejya.b);
                    try {
                        try {
                            dhpu dhpuVar2 = dhopVar.e;
                            this.a = feavVar;
                            this.b = dhopVar;
                            this.c = dhuhVarA;
                            this.d = objC;
                            this.g = 2;
                            objA = fdjy.a(new dhrg(1 == ((true ? 1 : 0) & ((2 & 1) ^ 1)), (dhrh) dhpuVar2, null), this);
                            dhopVar = dhopVar;
                            feavVar = feavVar;
                            dhuhVarA = dhuhVarA;
                            if (objA != fcylVar) {
                                dhvz dhvzVar42 = (dhvz) objA;
                                if (dhuhVarA != null) {
                                }
                                dhwt dhwtVar3 = dhopVar.c;
                                this.a = feavVar;
                                this.b = dhopVar;
                                this.c = dhuhVarA;
                                this.d = dhvzVar42;
                                this.e = objC;
                                this.f = dhopVar;
                                this.g = 3;
                                objA2 = dhwtVar3.a(dhvzVar42, this);
                                if (objA2 != fcylVar) {
                                }
                            }
                            return fcylVar;
                        } catch (dhvf e10) {
                            e = e10;
                            obj2 = dhopVar;
                            dhuhVar = dhuhVarA;
                            obj3 = objC;
                        }
                    } catch (dhwn unused) {
                        throw null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r102 = feavVar;
                    r102.d();
                    throw th;
                }
            } catch (dhwn unused2) {
                throw null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dhon(this.h, fcxyVar);
    }
}
