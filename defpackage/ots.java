package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ots {
    public final owd a;
    public final ouv b;
    public final fdpl c;
    public final fdae d;
    public final oql e;
    public final AtomicBoolean f;
    public final fdoa g;
    public final ott h;
    public final fdpl i;
    private final Object j;
    private final fdlt k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ots(Object obj, owd owdVar, ouv ouvVar, fdpl fdplVar, fdae fdaeVar) {
        owdVar.getClass();
        this.j = obj;
        this.a = owdVar;
        this.b = ouvVar;
        this.c = fdplVar;
        this.d = fdaeVar;
        if (ouvVar.f != Integer.MIN_VALUE && !owdVar.d()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.e = new oql();
        this.f = new AtomicBoolean(false);
        this.g = fdod.a(-2, 0, 6);
        this.h = new ott(ouvVar);
        fdlt fdltVar = new fdlt(null);
        this.k = fdltVar;
        this.i = new fdqz(new otn(this, null), owq.a(new opa(fdltVar, new otm(this, null), null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ovx i(orr orrVar, Object obj) {
        int i = orrVar == orr.a ? this.b.d : this.b.a;
        ouv ouvVar = this.b;
        orrVar.getClass();
        int iOrdinal = orrVar.ordinal();
        boolean z = ouvVar.c;
        if (iOrdinal == 0) {
            return new ovw(obj, i, z);
        }
        if (iOrdinal == 1) {
            if (obj != null) {
                return new ovv(obj, i, z);
            }
            throw new IllegalArgumentException("key cannot be null for prepend");
        }
        if (iOrdinal != 2) {
            throw new fctg();
        }
        if (obj != null) {
            return new ovu(obj, i, z);
        }
        throw new IllegalArgumentException("key cannot be null for append");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object j(otw otwVar, orr orrVar, int i, int i2) {
        int i3;
        orrVar.getClass();
        int iOrdinal = orrVar.ordinal();
        if (iOrdinal == 0) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (iOrdinal == 1) {
            i3 = otwVar.e;
        } else {
            if (iOrdinal != 2) {
                throw new fctg();
            }
            i3 = otwVar.f;
        }
        if (i != i3 || (otwVar.j.a(orrVar) instanceof orm) || i2 >= this.b.b) {
            return null;
        }
        return orrVar == orr.b ? ((owb) fcva.N(otwVar.c)).c : ((owb) fcva.S(otwVar.c)).d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object k(otw otwVar, orr orrVar, orm ormVar, fcxy fcxyVar) {
        orz orzVar = otwVar.j;
        if (!fdbq.f(orzVar.a(orrVar), ormVar)) {
            orzVar.d(orrVar, ormVar);
            Object objA = this.g.a(new ose(orzVar.b()), fcxyVar);
            if (objA == fcyl.a) {
                return objA;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        g();
        this.a.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String m(orr orrVar, Object obj, owc owcVar) {
        return owcVar == null ? a.j(obj, orrVar, "End ", " with loadkey ", ". Load CANCELLED.") : a.t(owcVar, obj, orrVar, "End ", " with loadKey ", ". Returned ");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(fdpl fdplVar, orr orrVar, fcxy fcxyVar) {
        Object objA = fdqc.a(oqf.a(oqf.b(fdplVar, new osv(null, this, orrVar)), new osw(orrVar, null))).a(new osx(this, orrVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        otb otbVar;
        ott ottVar;
        feav feavVar;
        if (fcxyVar instanceof otb) {
            otbVar = (otb) fcxyVar;
            int i = otbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                otbVar.c = i - Integer.MIN_VALUE;
            } else {
                otbVar = new otb(this, fcxyVar);
            }
        }
        Object obj = otbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = otbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ott ottVar2 = this.h;
            otbVar.d = ottVar2;
            feav feavVar2 = ottVar2.a;
            otbVar.e = (feaz) feavVar2;
            otbVar.c = 1;
            if (feavVar2.b(otbVar) == fcylVar) {
                return fcylVar;
            }
            ottVar = ottVar2;
            feavVar = feavVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feavVar = otbVar.e;
            ottVar = otbVar.d;
            fctl.b(obj);
        }
        try {
            return ottVar.b.e(this.e.a());
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:113:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5 A[PHI: r2
      0x00e5: PHI (r2v8 feav) = (r2v5 feav), (r2v12 feav) binds: [B:42:0x00e3, B:33:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011d A[PHI: r12
      0x011d: PHI (r12v12 java.lang.Object) = (r12v8 java.lang.Object), (r12v1 java.lang.Object) binds: [B:47:0x011b, B:31:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150 A[Catch: all -> 0x01ca, TryCatch #6 {all -> 0x01ca, blocks: (B:52:0x0139, B:54:0x0150, B:55:0x0157, B:57:0x015b), top: B:123:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015b A[Catch: all -> 0x01ca, TRY_LEAVE, TryCatch #6 {all -> 0x01ca, blocks: (B:52:0x0139, B:54:0x0150, B:55:0x0157, B:57:0x015b), top: B:123:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021a  */
    /* JADX WARN: Type inference failed for: r11v0, types: [ots] */
    /* JADX WARN: Type inference failed for: r12v7, types: [owd] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v10, types: [ovx] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        otc otcVar;
        ott ottVar;
        feav feavVar;
        otw otwVar;
        orr orrVar;
        owc owcVar;
        ott ottVar2;
        feav feavVar2;
        owc owcVar2;
        ott ottVar3;
        feav feavVar3;
        owb owbVar;
        boolean zH;
        ott ottVar4;
        feav feavVar4;
        owc owcVar3;
        feav feavVar5;
        fdoa fdoaVar;
        osg osgVarD;
        feav feavVar6;
        otw otwVar2;
        orm ormVar;
        orr orrVar2;
        if (fcxyVar instanceof otc) {
            otcVar = (otc) fcxyVar;
            int i = otcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                otcVar.e = i - Integer.MIN_VALUE;
            } else {
                otcVar = new otc(this, fcxyVar);
            }
        }
        Object objC = otcVar.c;
        fcyl fcylVar = fcyl.a;
        feav feavVarI = otcVar.e;
        try {
            switch (feavVarI) {
                case 0:
                    fctl.b(objC);
                    ottVar = this.h;
                    otcVar.a = ottVar;
                    feav feavVar7 = ottVar.a;
                    otcVar.b = feavVar7;
                    otcVar.e = 1;
                    if (feavVar7.b(otcVar) != fcylVar) {
                        feavVar = feavVar7;
                        otwVar = ottVar.b;
                        orrVar = orr.a;
                        otcVar.a = feavVar;
                        otcVar.b = null;
                        otcVar.e = 2;
                        if (f(otwVar, orrVar, otcVar) != fcylVar) {
                            feavVar.d();
                            Object obj = this.j;
                            feavVarI = i(orr.a, obj);
                            if (ovs.a(3)) {
                                ovs.b(3, "Start REFRESH with loadKey " + obj + " on " + this.a);
                            }
                            ?? r12 = this.a;
                            otcVar.a = null;
                            otcVar.e = 3;
                            objC = r12.c(feavVarI, otcVar);
                            if (objC != fcylVar) {
                                owcVar = (owc) objC;
                                if (!(owcVar instanceof owb)) {
                                    ottVar3 = this.h;
                                    otcVar.a = owcVar;
                                    otcVar.b = ottVar3;
                                    feavVar3 = ottVar3.a;
                                    otcVar.f = (feaz) feavVar3;
                                    otcVar.e = 4;
                                    if (feavVar3.b(otcVar) != fcylVar) {
                                        try {
                                            otw otwVar3 = ottVar3.b;
                                            orr orrVar3 = orr.a;
                                            owbVar = (owb) owcVar;
                                            zH = otwVar3.h(0, orrVar3, owbVar);
                                            orz orzVar = otwVar3.j;
                                            orzVar.d(orrVar3, oro.b);
                                            if (owbVar.c == null) {
                                                orzVar.d(orr.b, oro.a);
                                            }
                                            if (owbVar.d == null) {
                                                orzVar.d(orr.c, oro.a);
                                            }
                                            if (zH) {
                                                if (ovs.a(2)) {
                                                    ovs.b(2, m(orr.a, this.j, null));
                                                }
                                                return fctx.a;
                                            }
                                            if (ovs.a(3)) {
                                                ovs.b(3, m(orr.a, this.j, owcVar));
                                            }
                                            ottVar4 = this.h;
                                            otcVar.a = owcVar;
                                            otcVar.b = ottVar4;
                                            feavVar4 = ottVar4.a;
                                            otcVar.f = (feaz) feavVar4;
                                            otcVar.e = 5;
                                            if (feavVar4.b(otcVar) != fcylVar) {
                                                owcVar3 = owcVar;
                                                try {
                                                    otw otwVar4 = ottVar4.b;
                                                    fdoaVar = this.g;
                                                    osgVarD = otwVar4.d((owb) owcVar3, orr.a);
                                                    otcVar.a = owcVar3;
                                                    otcVar.b = feavVar4;
                                                    otcVar.f = null;
                                                    otcVar.e = 6;
                                                    if (fdoaVar.a(osgVarD, otcVar) != fcylVar) {
                                                        feavVar5 = feavVar4;
                                                        return fctx.a;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    feavVar5 = feavVar4;
                                                    throw th;
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                } else {
                                    if (!(owcVar instanceof ovy)) {
                                        if (!(owcVar instanceof ovz)) {
                                            throw new fctg();
                                        }
                                        if (ovs.a(2)) {
                                            ovs.b(2, m(orr.a, this.j, owcVar));
                                        }
                                        l();
                                        return fctx.a;
                                    }
                                    if (ovs.a(2)) {
                                        ovs.b(2, m(orr.a, this.j, owcVar));
                                    }
                                    ottVar2 = this.h;
                                    otcVar.a = owcVar;
                                    otcVar.b = ottVar2;
                                    feavVar2 = ottVar2.a;
                                    otcVar.f = (feaz) feavVar2;
                                    otcVar.e = 8;
                                    if (feavVar2.b(otcVar) != fcylVar) {
                                        owcVar2 = owcVar;
                                        try {
                                            otwVar2 = ottVar2.b;
                                            ormVar = new orm(((ovy) owcVar2).a);
                                            orrVar2 = orr.a;
                                            otcVar.a = feavVar2;
                                            otcVar.b = null;
                                            otcVar.f = null;
                                            otcVar.e = 9;
                                            if (k(otwVar2, orrVar2, ormVar, otcVar) != fcylVar) {
                                                feavVar6 = feavVar2;
                                                feavVar6.d();
                                                return fctx.a;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            feavVar6 = feavVar2;
                                            throw th;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return fcylVar;
                case 1:
                    feavVar = (feav) otcVar.b;
                    ottVar = (ott) otcVar.a;
                    fctl.b(objC);
                    otwVar = ottVar.b;
                    orrVar = orr.a;
                    otcVar.a = feavVar;
                    otcVar.b = null;
                    otcVar.e = 2;
                    if (f(otwVar, orrVar, otcVar) != fcylVar) {
                    }
                    return fcylVar;
                case 2:
                    feavVar = (feav) otcVar.a;
                    fctl.b(objC);
                    feavVar.d();
                    Object obj2 = this.j;
                    feavVarI = i(orr.a, obj2);
                    if (ovs.a(3)) {
                    }
                    ?? r122 = this.a;
                    otcVar.a = null;
                    otcVar.e = 3;
                    objC = r122.c(feavVarI, otcVar);
                    if (objC != fcylVar) {
                    }
                    return fcylVar;
                case 3:
                    fctl.b(objC);
                    owcVar = (owc) objC;
                    if (!(owcVar instanceof owb)) {
                    }
                    return fcylVar;
                case 4:
                    feavVar3 = otcVar.f;
                    ottVar3 = (ott) otcVar.b;
                    owc owcVar4 = (owc) otcVar.a;
                    fctl.b(objC);
                    owcVar = owcVar4;
                    otw otwVar32 = ottVar3.b;
                    orr orrVar32 = orr.a;
                    owbVar = (owb) owcVar;
                    zH = otwVar32.h(0, orrVar32, owbVar);
                    orz orzVar2 = otwVar32.j;
                    orzVar2.d(orrVar32, oro.b);
                    if (owbVar.c == null) {
                    }
                    if (owbVar.d == null) {
                    }
                    if (zH) {
                    }
                    break;
                case 5:
                    feavVar4 = otcVar.f;
                    ottVar4 = (ott) otcVar.b;
                    owcVar3 = (owc) otcVar.a;
                    fctl.b(objC);
                    otw otwVar42 = ottVar4.b;
                    fdoaVar = this.g;
                    osgVarD = otwVar42.d((owb) owcVar3, orr.a);
                    otcVar.a = owcVar3;
                    otcVar.b = feavVar4;
                    otcVar.f = null;
                    otcVar.e = 6;
                    if (fdoaVar.a(osgVarD, otcVar) != fcylVar) {
                    }
                    return fcylVar;
                case 6:
                    feavVar5 = (feav) otcVar.b;
                    try {
                        fctl.b(objC);
                        return fctx.a;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                case 7:
                    feaz feazVar = otcVar.f;
                    ott ottVar5 = (ott) otcVar.b;
                    owc owcVar5 = (owc) otcVar.a;
                    fctl.b(objC);
                    try {
                        ottVar5.b.e(this.e.a());
                        feazVar.d();
                        owb owbVar2 = (owb) owcVar5;
                        owbVar2.c.getClass();
                        owbVar2.d.getClass();
                        return fctx.a;
                    } catch (Throwable th4) {
                        feazVar.d();
                        throw th4;
                    }
                case 8:
                    feavVar2 = otcVar.f;
                    ottVar2 = (ott) otcVar.b;
                    owcVar2 = (owc) otcVar.a;
                    fctl.b(objC);
                    otwVar2 = ottVar2.b;
                    ormVar = new orm(((ovy) owcVar2).a);
                    orrVar2 = orr.a;
                    otcVar.a = feavVar2;
                    otcVar.b = null;
                    otcVar.f = null;
                    otcVar.e = 9;
                    if (k(otwVar2, orrVar2, ormVar, otcVar) != fcylVar) {
                    }
                    return fcylVar;
                case 9:
                    feavVar6 = (feav) otcVar.a;
                    try {
                        fctl.b(objC);
                        feavVar6.d();
                        return fctx.a;
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:226:0x0629) to fix multi-entry loop: BACK_EDGE: B:226:0x0629 -> B:83:0x02cd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x00bb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:291:0x0027 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:300:0x02cd */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x02cd, code lost:
    
        r4 = r6;
        r8 = r7;
        r11 = r17;
        r6 = r18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x040f A[Catch: all -> 0x064a, TRY_LEAVE, TryCatch #4 {all -> 0x064a, blocks: (B:132:0x03f4, B:201:0x0573, B:204:0x0587, B:205:0x05b1, B:136:0x040f, B:228:0x0633, B:229:0x0645), top: B:293:0x03f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0483 A[Catch: all -> 0x0646, TryCatch #2 {all -> 0x0646, blocks: (B:183:0x04c7, B:185:0x04d3, B:189:0x04eb, B:191:0x04f2, B:192:0x0500, B:199:0x055f, B:193:0x051a, B:194:0x052e, B:195:0x052f, B:197:0x0536, B:198:0x053f, B:138:0x0413, B:141:0x041d, B:144:0x0424, B:147:0x042b, B:149:0x0431, B:151:0x0439, B:153:0x0442, B:155:0x0460, B:157:0x0469, B:159:0x046e, B:161:0x0475, B:165:0x0483, B:167:0x048c, B:169:0x049a, B:171:0x04a1, B:173:0x04ac, B:181:0x04c2, B:176:0x04b3, B:178:0x04b7, B:180:0x04c0, B:179:0x04bc, B:172:0x04a8, B:168:0x0497, B:158:0x046c, B:154:0x0454), top: B:289:0x04c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05d5 A[Catch: all -> 0x00bb, TryCatch #6 {all -> 0x00bb, blocks: (B:208:0x05c0, B:210:0x05d5, B:212:0x05df, B:214:0x05e3, B:216:0x05e8, B:215:0x05e6, B:217:0x05eb, B:19:0x0084, B:22:0x00b0), top: B:291:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a1 A[Catch: all -> 0x070b, TRY_LEAVE, TryCatch #5 {all -> 0x070b, blocks: (B:76:0x028e, B:78:0x02a1), top: B:294:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x032a  */
    /* JADX WARN: Type inference failed for: r24v0, types: [ots] */
    /* JADX WARN: Type inference failed for: r4v0, types: [fcyl] */
    /* JADX WARN: Type inference failed for: r4v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r4v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [feav] */
    /* JADX WARN: Type inference failed for: r5v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(orr orrVar, oqg oqgVar, fcxy fcxyVar) throws Throwable {
        otd otdVar;
        ott ottVar;
        oqg oqgVar2;
        feav feavVar;
        fdcg fdcgVar;
        int iOrdinal;
        fdci fdciVar;
        feav feavVar2;
        orr orrVar2;
        oqg oqgVar3;
        fdci fdciVar2;
        ott ottVar2;
        feav feavVar3;
        Object objJ;
        fdci fdciVar3;
        fdcg fdcgVar2;
        oqg oqgVar4;
        orr orrVar3;
        Object obj;
        fdce fdceVar;
        ovx ovxVarI;
        fdcg fdcgVar3;
        oqg oqgVar5;
        orr orrVar4;
        fdce fdceVar2;
        fdci fdciVar4;
        ott ottVar3;
        feav feavVar4;
        owc owcVar;
        feav feavVar5;
        ott ottVar4;
        owc owcVar2;
        Object obj2;
        otw otwVar;
        oqg oqgVar6;
        orr orrVar5;
        ott ottVar5;
        orr orrVar6;
        ovx ovxVar;
        oqg oqgVar7;
        feav feavVar6;
        fdcg fdcgVar4;
        otw otwVar2;
        owc owcVar3;
        orr orrVar7;
        String str;
        boolean z;
        Object obj3;
        owc owcVar4;
        ovx ovxVar2;
        orm ormVar;
        feav feavVar7;
        osg osgVarD;
        fdoa fdoaVar;
        Object obj4;
        int i;
        feav feavVar8;
        owc owcVar5;
        List list;
        osb osbVar;
        int iE;
        int i2;
        feav feavVar9;
        Object obj5;
        owb owbVar;
        Object obj6;
        Object obj7;
        Object obj8;
        orr orrVar8 = orrVar;
        if (fcxyVar instanceof otd) {
            otdVar = (otd) fcxyVar;
            int i3 = otdVar.l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                otdVar.l = i3 - Integer.MIN_VALUE;
            } else {
                otdVar = new otd(this, fcxyVar);
            }
        }
        Object objC = otdVar.j;
        ?? r4 = fcyl.a;
        ?? r5 = otdVar.l;
        String str2 = "Use doInitialLoad for LoadType == REFRESH";
        boolean z2 = true;
        try {
            try {
                switch (r5) {
                    case 0:
                        fctl.b(objC);
                        if (orrVar8 == orr.a) {
                            throw new IllegalArgumentException("Use doInitialLoad for LoadType == REFRESH");
                        }
                        fdcg fdcgVar5 = new fdcg();
                        ottVar = this.h;
                        otdVar.m = orrVar8;
                        oqgVar2 = oqgVar;
                        otdVar.n = oqgVar2;
                        otdVar.a = fdcgVar5;
                        otdVar.b = ottVar;
                        feavVar = ottVar.a;
                        otdVar.c = feavVar;
                        otdVar.l = 1;
                        Object obj9 = r4;
                        if (feavVar.b(otdVar) != r4) {
                            fdcgVar = fdcgVar5;
                            try {
                                otw otwVar3 = ottVar.b;
                                iOrdinal = orrVar8.ordinal();
                                if (iOrdinal != 0) {
                                    throw new IllegalStateException("Use doInitialLoad for LoadType == REFRESH");
                                }
                                if (iOrdinal == 1) {
                                    int i4 = otwVar3.d + oqgVar2.b.e;
                                    List list2 = otwVar3.c;
                                    int iE2 = i4 - 1;
                                    if (iE2 > fcva.e(list2)) {
                                        fdcgVar.a += this.b.a * (iE2 - fcva.e(list2));
                                        iE2 = fcva.e(list2);
                                    }
                                    if (iE2 >= 0) {
                                        int i5 = 0;
                                        while (true) {
                                            fdcgVar.a += ((owb) list2.get(i5)).b.size();
                                            if (i5 != iE2) {
                                                i5++;
                                            }
                                        }
                                    }
                                } else {
                                    if (iOrdinal != 2) {
                                        throw new fctg();
                                    }
                                    int i6 = otwVar3.d + oqgVar2.b.f + 1;
                                    if (i6 < 0) {
                                        fdcgVar.a += this.b.a * (-i6);
                                        i6 = 0;
                                    }
                                    List list3 = otwVar3.c;
                                    int iE3 = fcva.e(list3);
                                    if (i6 <= iE3) {
                                        while (true) {
                                            fdcgVar.a += ((owb) list3.get(i6)).b.size();
                                            if (i6 != iE3) {
                                                i6++;
                                            }
                                        }
                                    }
                                }
                                feavVar.d();
                                fdciVar = new fdci();
                                ott ottVar6 = this.h;
                                otdVar.m = orrVar8;
                                otdVar.n = oqgVar2;
                                otdVar.a = fdcgVar;
                                otdVar.b = fdciVar;
                                otdVar.c = ottVar6;
                                feavVar2 = ottVar6.a;
                                otdVar.d = feavVar2;
                                otdVar.e = fdciVar;
                                otdVar.l = 2;
                                obj9 = r4;
                                if (feavVar2.b(otdVar) != r4) {
                                    orrVar2 = orrVar8;
                                    oqgVar3 = oqgVar2;
                                    fdciVar2 = fdciVar;
                                    ottVar2 = ottVar6;
                                    try {
                                        otw otwVar4 = ottVar2.b;
                                        objJ = j(otwVar4, orrVar2, oqgVar3.a, oqgVar3.b.a(orrVar2) + fdcgVar.a);
                                        if (objJ != null) {
                                            feavVar3 = feavVar2;
                                            fdciVar3 = fdciVar;
                                            fdcgVar2 = fdcgVar;
                                            oqgVar4 = oqgVar3;
                                            orrVar3 = orrVar2;
                                            obj = null;
                                            feavVar3.d();
                                            fdciVar2.a = obj;
                                            fdceVar = new fdce();
                                            obj8 = fdciVar3.a;
                                            if (obj8 != null) {
                                            }
                                            return fctx.a;
                                        }
                                        otdVar.m = orrVar2;
                                        otdVar.n = oqgVar3;
                                        otdVar.a = fdcgVar;
                                        otdVar.b = fdciVar;
                                        otdVar.c = feavVar2;
                                        otdVar.d = objJ;
                                        otdVar.e = fdciVar2;
                                        otdVar.l = 3;
                                        obj9 = r4;
                                        if (f(otwVar4, orrVar2, otdVar) != r4) {
                                            feavVar3 = feavVar2;
                                            obj = objJ;
                                            fdciVar3 = fdciVar;
                                            fdcgVar2 = fdcgVar;
                                            oqgVar4 = oqgVar3;
                                            orrVar3 = orrVar2;
                                            feavVar3.d();
                                            fdciVar2.a = obj;
                                            fdceVar = new fdce();
                                            obj8 = fdciVar3.a;
                                            if (obj8 != null) {
                                                ovxVarI = i(orrVar3, obj8);
                                                if (ovs.a(3)) {
                                                    ovs.b(3, "Start " + orrVar3 + " with loadKey " + fdciVar3.a + " on " + this.a);
                                                }
                                                owd owdVar = this.a;
                                                otdVar.m = orrVar3;
                                                otdVar.n = oqgVar4;
                                                otdVar.a = fdcgVar2;
                                                otdVar.b = fdciVar3;
                                                otdVar.c = fdceVar;
                                                otdVar.d = ovxVarI;
                                                otdVar.e = null;
                                                otdVar.f = null;
                                                otdVar.l = 4;
                                                objC = owdVar.c(ovxVarI, otdVar);
                                                obj9 = r4;
                                                if (objC != r4) {
                                                    fdceVar2 = fdceVar;
                                                    fdciVar4 = fdciVar3;
                                                    fdcgVar3 = fdcgVar2;
                                                    oqgVar5 = oqgVar4;
                                                    orrVar4 = orrVar3;
                                                    obj6 = r4;
                                                    owcVar2 = (owc) objC;
                                                    if (!(owcVar2 instanceof owb)) {
                                                        obj2 = obj6;
                                                        if (!(owcVar2 instanceof ovy)) {
                                                            if (!(owcVar2 instanceof ovz)) {
                                                                throw new fctg();
                                                            }
                                                            if (ovs.a(2)) {
                                                                ovs.b(2, m(orrVar4, fdciVar4.a, owcVar2));
                                                            }
                                                            l();
                                                            return fctx.a;
                                                        }
                                                        if (ovs.a(2)) {
                                                            ovs.b(2, m(orrVar4, fdciVar4.a, owcVar2));
                                                        }
                                                        ottVar4 = this.h;
                                                        otdVar.m = orrVar4;
                                                        otdVar.n = oqgVar5;
                                                        otdVar.a = owcVar2;
                                                        otdVar.b = ottVar4;
                                                        feavVar5 = ottVar4.a;
                                                        otdVar.c = feavVar5;
                                                        otdVar.d = null;
                                                        otdVar.l = 6;
                                                        if (feavVar5.b(otdVar) == obj2) {
                                                            return obj2;
                                                        }
                                                        feav feavVar10 = feavVar5;
                                                        otwVar = ottVar4.b;
                                                        ormVar = new orm(((ovy) owcVar2).a);
                                                        otdVar.m = orrVar4;
                                                        otdVar.n = oqgVar5;
                                                        otdVar.a = feavVar10;
                                                        otdVar.b = otwVar;
                                                        otdVar.c = null;
                                                        otdVar.l = 7;
                                                        if (k(otwVar, orrVar4, ormVar, otdVar) != obj2) {
                                                            return obj2;
                                                        }
                                                        oqgVar6 = oqgVar5;
                                                        orrVar5 = orrVar4;
                                                        r4 = feavVar10;
                                                        otwVar.i.put(orrVar5, oqgVar6.b);
                                                        r4.d();
                                                        return fctx.a;
                                                    }
                                                    int iOrdinal2 = orrVar4.ordinal();
                                                    if (iOrdinal2 == z2) {
                                                        obj7 = ((owb) owcVar2).c;
                                                    } else {
                                                        if (iOrdinal2 != 2) {
                                                            throw new IllegalArgumentException(str2);
                                                        }
                                                        obj7 = ((owb) owcVar2).d;
                                                    }
                                                    if (fdbq.f(obj7, fdciVar4.a)) {
                                                        orr orrVar9 = orr.b;
                                                        StringBuilder sb = new StringBuilder("The same value, ");
                                                        sb.append(fdciVar4.a);
                                                        sb.append(", was passed as the ");
                                                        sb.append(orrVar4 == orrVar9 ? "prevKey" : "nextKey");
                                                        sb.append(" in two\n                            | sequential Pages loaded from a PagingSource. Re-using load keys in\n                            | PagingSource is often an error, and must be explicitly enabled by\n                            | overriding PagingSource.keyReuseSupported.\n                            ");
                                                        throw new IllegalStateException(fdgn.c(sb.toString(), "|"));
                                                    }
                                                    ottVar3 = this.h;
                                                    otdVar.m = orrVar4;
                                                    otdVar.n = oqgVar5;
                                                    otdVar.a = fdcgVar3;
                                                    otdVar.b = fdciVar4;
                                                    otdVar.c = fdceVar2;
                                                    otdVar.d = ovxVarI;
                                                    otdVar.e = owcVar2;
                                                    otdVar.f = ottVar3;
                                                    feavVar4 = ottVar3.a;
                                                    otdVar.g = feavVar4;
                                                    otdVar.l = 5;
                                                    obj9 = obj6;
                                                    if (feavVar4.b(otdVar) != obj6) {
                                                        owcVar = owcVar2;
                                                        obj5 = obj6;
                                                        try {
                                                            owbVar = (owb) owcVar;
                                                            if (ottVar3.b.h(oqgVar5.a, orrVar4, owbVar)) {
                                                                if (ovs.a(3)) {
                                                                    ovs.b(3, m(orrVar4, fdciVar4.a, owcVar));
                                                                }
                                                                fdcgVar3.a += owbVar.b.size();
                                                                orr orrVar10 = orr.b;
                                                                if ((orrVar4 == orrVar10 && owbVar.c == null) || (orrVar4 == orr.c && owbVar.d == null)) {
                                                                    fdceVar2.a = z2;
                                                                }
                                                                if (orrVar4.ordinal() == z2) {
                                                                    orrVar10 = orr.c;
                                                                }
                                                                orrVar6 = orrVar10;
                                                                ott ottVar7 = this.h;
                                                                otdVar.m = orrVar4;
                                                                otdVar.n = oqgVar5;
                                                                otdVar.a = fdcgVar3;
                                                                otdVar.b = fdciVar4;
                                                                otdVar.c = fdceVar2;
                                                                otdVar.d = ovxVarI;
                                                                otdVar.e = owcVar;
                                                                otdVar.f = orrVar6;
                                                                otdVar.g = ottVar7;
                                                                feavVar6 = ottVar7.a;
                                                                otdVar.o = (feaz) feavVar6;
                                                                otdVar.l = 8;
                                                                obj9 = obj5;
                                                                if (feavVar6.b(otdVar) != obj5) {
                                                                    ottVar5 = ottVar7;
                                                                    oqgVar7 = oqgVar5;
                                                                    fdciVar3 = fdciVar4;
                                                                    ovxVar = ovxVarI;
                                                                    fdcgVar4 = fdcgVar3;
                                                                    fdceVar = fdceVar2;
                                                                    obj4 = obj5;
                                                                    try {
                                                                        otw otwVar5 = ottVar5.b;
                                                                        oxh oxhVar = oqgVar7.b;
                                                                        orrVar6.getClass();
                                                                        ouv ouvVar = otwVar5.a;
                                                                        str = str2;
                                                                        i = ouvVar.e;
                                                                        Object obj10 = obj4;
                                                                        if (i != Integer.MAX_VALUE) {
                                                                            owcVar5 = owcVar;
                                                                            feavVar8 = feavVar6;
                                                                        } else {
                                                                            List list4 = otwVar5.c;
                                                                            feavVar8 = feavVar6;
                                                                            owcVar5 = owcVar;
                                                                            if (list4.size() > 2 && otwVar5.c() > i) {
                                                                                if (orrVar6 == orr.a) {
                                                                                    Objects.toString(orrVar6);
                                                                                    throw new IllegalArgumentException("Drop LoadType must be PREPEND or APPEND, but got ".concat(orrVar6.toString()));
                                                                                }
                                                                                int i7 = 0;
                                                                                int i8 = 0;
                                                                                while (i7 < list4.size() && otwVar5.c() - i8 > i) {
                                                                                    int i9 = i;
                                                                                    int size = orrVar6.ordinal() != 1 ? ((owb) list4.get(fcva.e(list4) - i7)).b.size() : ((owb) list4.get(i7)).b.size();
                                                                                    list = list4;
                                                                                    if (((orrVar6.ordinal() != 1 ? oxhVar.d : oxhVar.c) - i8) - size >= ouvVar.b) {
                                                                                        i8 += size;
                                                                                        i7++;
                                                                                        i = i9;
                                                                                        list4 = list;
                                                                                    } else if (i7 != 0) {
                                                                                        int iE4 = orrVar6.ordinal() != 1 ? (fcva.e(list) - otwVar5.d) - (i7 - 1) : -otwVar5.d;
                                                                                        if (orrVar6.ordinal() != 1) {
                                                                                            iE = fcva.e(list);
                                                                                            i2 = otwVar5.d;
                                                                                        } else {
                                                                                            iE = i7 - 1;
                                                                                            i2 = otwVar5.d;
                                                                                        }
                                                                                        osbVar = new osb(orrVar6, iE4, iE - i2, ouvVar.c ? (orrVar6 == orr.b ? otwVar5.b() : otwVar5.a()) + i8 : 0);
                                                                                        if (osbVar != null) {
                                                                                            try {
                                                                                                if (osbVar.a() > otwVar5.c.size()) {
                                                                                                    throw new IllegalStateException("invalid drop count. have " + otwVar5.c.size() + " but wanted to drop " + osbVar.a());
                                                                                                }
                                                                                                Map map = otwVar5.i;
                                                                                                orr orrVar11 = osbVar.a;
                                                                                                map.remove(orrVar11);
                                                                                                otwVar5.j.d(orrVar11, oro.b);
                                                                                                int iOrdinal3 = orrVar11.ordinal();
                                                                                                if (iOrdinal3 == 1) {
                                                                                                    int iA = osbVar.a();
                                                                                                    for (int i10 = 0; i10 < iA; i10++) {
                                                                                                        otwVar5.b.remove(0);
                                                                                                    }
                                                                                                    otwVar5.d -= osbVar.a();
                                                                                                    otwVar5.g(osbVar.d);
                                                                                                    z = true;
                                                                                                    int i11 = otwVar5.e + 1;
                                                                                                    otwVar5.e = i11;
                                                                                                    otwVar5.g.b(Integer.valueOf(i11));
                                                                                                } else {
                                                                                                    if (iOrdinal3 != 2) {
                                                                                                        orr orrVar12 = osbVar.a;
                                                                                                        Objects.toString(orrVar12);
                                                                                                        throw new IllegalArgumentException("cannot drop ".concat(orrVar12.toString()));
                                                                                                    }
                                                                                                    int iA2 = osbVar.a();
                                                                                                    for (int i12 = 0; i12 < iA2; i12++) {
                                                                                                        otwVar5.b.remove(r7.size() - 1);
                                                                                                    }
                                                                                                    otwVar5.f(osbVar.d);
                                                                                                    int i13 = otwVar5.f + 1;
                                                                                                    otwVar5.f = i13;
                                                                                                    otwVar5.h.b(Integer.valueOf(i13));
                                                                                                    z = true;
                                                                                                }
                                                                                                fdoa fdoaVar2 = this.g;
                                                                                                otdVar.m = orrVar4;
                                                                                                otdVar.n = oqgVar7;
                                                                                                otdVar.a = fdcgVar4;
                                                                                                otdVar.b = fdciVar3;
                                                                                                otdVar.c = fdceVar;
                                                                                                otdVar.d = ovxVar;
                                                                                                owcVar3 = owcVar5;
                                                                                                otdVar.e = owcVar3;
                                                                                                feavVar9 = feavVar8;
                                                                                                otdVar.f = feavVar9;
                                                                                                otdVar.g = otwVar5;
                                                                                                otdVar.o = null;
                                                                                                otdVar.l = 9;
                                                                                                Object objA = fdoaVar2.a(osbVar, otdVar);
                                                                                                obj3 = obj10;
                                                                                                if (objA == obj3) {
                                                                                                    return obj3;
                                                                                                }
                                                                                            } catch (Throwable th) {
                                                                                                th = th;
                                                                                                feavVar6 = feavVar8;
                                                                                                r5 = feavVar6;
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            feavVar9 = feavVar8;
                                                                                            owcVar3 = owcVar5;
                                                                                            obj3 = obj10;
                                                                                            z = true;
                                                                                        }
                                                                                        orrVar7 = orrVar4;
                                                                                        fdcgVar2 = fdcgVar4;
                                                                                        otwVar2 = otwVar5;
                                                                                        r5 = feavVar9;
                                                                                        oqgVar4 = oqgVar7;
                                                                                        fdciVar3.a = j(otwVar2, orrVar7, oqgVar4.a, oqgVar4.b.a(orrVar7) + fdcgVar2.a);
                                                                                        if (fdciVar3.a == null) {
                                                                                            orz orzVar = otwVar2.j;
                                                                                            if (!(orzVar.a(orrVar7) instanceof orm)) {
                                                                                                orzVar.d(orrVar7, fdceVar.a ? oro.a : oro.b);
                                                                                            }
                                                                                        }
                                                                                        osgVarD = otwVar2.d((owb) owcVar3, orrVar7);
                                                                                        fdoaVar = this.g;
                                                                                        otdVar.m = orrVar7;
                                                                                        otdVar.n = oqgVar4;
                                                                                        otdVar.a = fdcgVar2;
                                                                                        otdVar.b = fdciVar3;
                                                                                        otdVar.c = fdceVar;
                                                                                        otdVar.d = ovxVar;
                                                                                        otdVar.e = owcVar3;
                                                                                        otdVar.f = r5;
                                                                                        otdVar.g = null;
                                                                                        otdVar.o = null;
                                                                                        otdVar.l = 10;
                                                                                        if (fdoaVar.a(osgVarD, otdVar) != obj3) {
                                                                                            return obj3;
                                                                                        }
                                                                                        owcVar4 = owcVar3;
                                                                                        ovxVar2 = ovxVar;
                                                                                        feavVar7 = r5;
                                                                                        feavVar7.d();
                                                                                        if (ovxVar2 instanceof ovv) {
                                                                                            Object obj11 = ((owb) owcVar4).c;
                                                                                        }
                                                                                        if (ovxVar2 instanceof ovu) {
                                                                                            r4 = obj3;
                                                                                            orrVar3 = orrVar7;
                                                                                            z2 = z;
                                                                                            str2 = str;
                                                                                        } else {
                                                                                            Object obj12 = ((owb) owcVar4).d;
                                                                                            r4 = obj3;
                                                                                            orrVar3 = orrVar7;
                                                                                            z2 = z;
                                                                                            str2 = str;
                                                                                        }
                                                                                        obj8 = fdciVar3.a;
                                                                                        if (obj8 != null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                list = list4;
                                                                                if (i7 != 0) {
                                                                                }
                                                                            }
                                                                        }
                                                                        osbVar = null;
                                                                        if (osbVar != null) {
                                                                        }
                                                                        orrVar7 = orrVar4;
                                                                        fdcgVar2 = fdcgVar4;
                                                                        otwVar2 = otwVar5;
                                                                        r5 = feavVar9;
                                                                        oqgVar4 = oqgVar7;
                                                                        fdciVar3.a = j(otwVar2, orrVar7, oqgVar4.a, oqgVar4.b.a(orrVar7) + fdcgVar2.a);
                                                                        if (fdciVar3.a == null) {
                                                                        }
                                                                        osgVarD = otwVar2.d((owb) owcVar3, orrVar7);
                                                                        fdoaVar = this.g;
                                                                        otdVar.m = orrVar7;
                                                                        otdVar.n = oqgVar4;
                                                                        otdVar.a = fdcgVar2;
                                                                        otdVar.b = fdciVar3;
                                                                        otdVar.c = fdceVar;
                                                                        otdVar.d = ovxVar;
                                                                        otdVar.e = owcVar3;
                                                                        otdVar.f = r5;
                                                                        otdVar.g = null;
                                                                        otdVar.o = null;
                                                                        otdVar.l = 10;
                                                                        if (fdoaVar.a(osgVarD, otdVar) != obj3) {
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                    }
                                                                }
                                                            } else if (ovs.a(2)) {
                                                                ovs.b(2, m(orrVar4, fdciVar4.a, null));
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            }
                                            return fctx.a;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        feavVar3 = feavVar2;
                                        throw th;
                                    }
                                }
                            } finally {
                            }
                        }
                        return obj9;
                    case 1:
                        feav feavVar11 = (feav) otdVar.c;
                        ottVar = (ott) otdVar.b;
                        fdcg fdcgVar6 = (fdcg) otdVar.a;
                        oqg oqgVar8 = otdVar.n;
                        orr orrVar13 = otdVar.m;
                        fctl.b(objC);
                        feavVar = feavVar11;
                        orrVar8 = orrVar13;
                        fdcgVar = fdcgVar6;
                        oqgVar2 = oqgVar8;
                        otw otwVar32 = ottVar.b;
                        iOrdinal = orrVar8.ordinal();
                        if (iOrdinal != 0) {
                        }
                        break;
                    case 2:
                        fdciVar2 = (fdci) otdVar.e;
                        feavVar2 = (feav) otdVar.d;
                        ottVar2 = (ott) otdVar.c;
                        fdciVar = (fdci) otdVar.b;
                        fdcgVar = (fdcg) otdVar.a;
                        oqgVar3 = otdVar.n;
                        orrVar2 = otdVar.m;
                        fctl.b(objC);
                        otw otwVar42 = ottVar2.b;
                        objJ = j(otwVar42, orrVar2, oqgVar3.a, oqgVar3.b.a(orrVar2) + fdcgVar.a);
                        if (objJ != null) {
                        }
                        break;
                    case 3:
                        fdciVar2 = (fdci) otdVar.e;
                        obj = otdVar.d;
                        feavVar3 = (feav) otdVar.c;
                        fdciVar = (fdci) otdVar.b;
                        fdcgVar = (fdcg) otdVar.a;
                        oqgVar3 = otdVar.n;
                        orrVar2 = otdVar.m;
                        try {
                            fctl.b(objC);
                            fdciVar3 = fdciVar;
                            fdcgVar2 = fdcgVar;
                            oqgVar4 = oqgVar3;
                            orrVar3 = orrVar2;
                            feavVar3.d();
                            fdciVar2.a = obj;
                            fdceVar = new fdce();
                            obj8 = fdciVar3.a;
                            if (obj8 != null) {
                            }
                            return fctx.a;
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                    case 4:
                        ovxVarI = (ovx) otdVar.d;
                        fdce fdceVar3 = (fdce) otdVar.c;
                        fdci fdciVar5 = (fdci) otdVar.b;
                        fdcg fdcgVar7 = (fdcg) otdVar.a;
                        oqg oqgVar9 = otdVar.n;
                        orr orrVar14 = otdVar.m;
                        fctl.b(objC);
                        fdcgVar3 = fdcgVar7;
                        oqgVar5 = oqgVar9;
                        orrVar4 = orrVar14;
                        fdceVar2 = fdceVar3;
                        fdciVar4 = fdciVar5;
                        obj6 = r4;
                        owcVar2 = (owc) objC;
                        if (!(owcVar2 instanceof owb)) {
                        }
                        break;
                    case 5:
                        feav feavVar12 = (feav) otdVar.g;
                        ottVar3 = (ott) otdVar.f;
                        owc owcVar6 = (owc) otdVar.e;
                        ovx ovxVar3 = (ovx) otdVar.d;
                        fdceVar2 = (fdce) otdVar.c;
                        fdciVar4 = (fdci) otdVar.b;
                        fdcgVar3 = (fdcg) otdVar.a;
                        oqgVar5 = otdVar.n;
                        orrVar4 = otdVar.m;
                        fctl.b(objC);
                        feavVar4 = feavVar12;
                        ovxVarI = ovxVar3;
                        owcVar = owcVar6;
                        obj5 = r4;
                        owbVar = (owb) owcVar;
                        if (ottVar3.b.h(oqgVar5.a, orrVar4, owbVar)) {
                        }
                        break;
                    case 6:
                        feavVar5 = (feav) otdVar.c;
                        ottVar4 = (ott) otdVar.b;
                        owc owcVar7 = (owc) otdVar.a;
                        oqg oqgVar10 = otdVar.n;
                        orr orrVar15 = otdVar.m;
                        fctl.b(objC);
                        owcVar2 = owcVar7;
                        oqgVar5 = oqgVar10;
                        orrVar4 = orrVar15;
                        obj2 = r4;
                        feav feavVar102 = feavVar5;
                        otwVar = ottVar4.b;
                        ormVar = new orm(((ovy) owcVar2).a);
                        otdVar.m = orrVar4;
                        otdVar.n = oqgVar5;
                        otdVar.a = feavVar102;
                        otdVar.b = otwVar;
                        otdVar.c = null;
                        otdVar.l = 7;
                        if (k(otwVar, orrVar4, ormVar, otdVar) != obj2) {
                        }
                        break;
                    case 7:
                        otwVar = (otw) otdVar.b;
                        feav feavVar13 = (feav) otdVar.a;
                        oqgVar6 = otdVar.n;
                        orrVar5 = otdVar.m;
                        fctl.b(objC);
                        r4 = feavVar13;
                        otwVar.i.put(orrVar5, oqgVar6.b);
                        r4.d();
                        return fctx.a;
                    case 8:
                        feaz feazVar = otdVar.o;
                        ottVar5 = (ott) otdVar.g;
                        orrVar6 = (orr) otdVar.f;
                        owcVar = (owc) otdVar.e;
                        ovxVar = (ovx) otdVar.d;
                        fdceVar = (fdce) otdVar.c;
                        fdciVar3 = (fdci) otdVar.b;
                        fdcg fdcgVar8 = (fdcg) otdVar.a;
                        oqg oqgVar11 = otdVar.n;
                        orr orrVar16 = otdVar.m;
                        fctl.b(objC);
                        oqgVar7 = oqgVar11;
                        feavVar6 = feazVar;
                        fdcgVar4 = fdcgVar8;
                        orrVar4 = orrVar16;
                        obj4 = r4;
                        otw otwVar52 = ottVar5.b;
                        oxh oxhVar2 = oqgVar7.b;
                        orrVar6.getClass();
                        ouv ouvVar2 = otwVar52.a;
                        str = str2;
                        i = ouvVar2.e;
                        Object obj102 = obj4;
                        if (i != Integer.MAX_VALUE) {
                        }
                        osbVar = null;
                        if (osbVar != null) {
                        }
                        orrVar7 = orrVar4;
                        fdcgVar2 = fdcgVar4;
                        otwVar2 = otwVar52;
                        r5 = feavVar9;
                        oqgVar4 = oqgVar7;
                        fdciVar3.a = j(otwVar2, orrVar7, oqgVar4.a, oqgVar4.b.a(orrVar7) + fdcgVar2.a);
                        if (fdciVar3.a == null) {
                        }
                        osgVarD = otwVar2.d((owb) owcVar3, orrVar7);
                        fdoaVar = this.g;
                        otdVar.m = orrVar7;
                        otdVar.n = oqgVar4;
                        otdVar.a = fdcgVar2;
                        otdVar.b = fdciVar3;
                        otdVar.c = fdceVar;
                        otdVar.d = ovxVar;
                        otdVar.e = owcVar3;
                        otdVar.f = r5;
                        otdVar.g = null;
                        otdVar.o = null;
                        otdVar.l = 10;
                        if (fdoaVar.a(osgVarD, otdVar) != obj3) {
                        }
                        break;
                    case 9:
                        otwVar2 = (otw) otdVar.g;
                        feav feavVar14 = (feav) otdVar.f;
                        owcVar3 = (owc) otdVar.e;
                        ovxVar = (ovx) otdVar.d;
                        fdceVar = (fdce) otdVar.c;
                        fdciVar3 = (fdci) otdVar.b;
                        fdcgVar2 = (fdcg) otdVar.a;
                        oqgVar4 = otdVar.n;
                        orrVar7 = otdVar.m;
                        fctl.b(objC);
                        str = "Use doInitialLoad for LoadType == REFRESH";
                        z = true;
                        obj3 = r4;
                        r5 = feavVar14;
                        fdciVar3.a = j(otwVar2, orrVar7, oqgVar4.a, oqgVar4.b.a(orrVar7) + fdcgVar2.a);
                        if (fdciVar3.a == null) {
                        }
                        osgVarD = otwVar2.d((owb) owcVar3, orrVar7);
                        fdoaVar = this.g;
                        otdVar.m = orrVar7;
                        otdVar.n = oqgVar4;
                        otdVar.a = fdcgVar2;
                        otdVar.b = fdciVar3;
                        otdVar.c = fdceVar;
                        otdVar.d = ovxVar;
                        otdVar.e = owcVar3;
                        otdVar.f = r5;
                        otdVar.g = null;
                        otdVar.o = null;
                        otdVar.l = 10;
                        if (fdoaVar.a(osgVarD, otdVar) != obj3) {
                        }
                        break;
                    case 10:
                        feav feavVar15 = (feav) otdVar.f;
                        owcVar4 = (owc) otdVar.e;
                        ovxVar2 = (ovx) otdVar.d;
                        fdceVar = (fdce) otdVar.c;
                        fdciVar3 = (fdci) otdVar.b;
                        fdcgVar2 = (fdcg) otdVar.a;
                        oqgVar4 = otdVar.n;
                        orr orrVar17 = otdVar.m;
                        fctl.b(objC);
                        str = "Use doInitialLoad for LoadType == REFRESH";
                        orrVar7 = orrVar17;
                        z = true;
                        obj3 = r4;
                        feavVar7 = feavVar15;
                        feavVar7.d();
                        if (ovxVar2 instanceof ovv) {
                        }
                        if (ovxVar2 instanceof ovu) {
                        }
                        obj8 = fdciVar3.a;
                        if (obj8 != null) {
                        }
                        return fctx.a;
                    case 11:
                        int i14 = otdVar.i;
                        int i15 = otdVar.h;
                        feav feavVar16 = (feav) otdVar.e;
                        ott ottVar8 = (ott) otdVar.d;
                        fdceVar = (fdce) otdVar.c;
                        fdciVar3 = (fdci) otdVar.b;
                        fdcgVar2 = (fdcg) otdVar.a;
                        oqgVar4 = otdVar.n;
                        orrVar3 = otdVar.m;
                        fctl.b(objC);
                        try {
                            ottVar8.b.e(this.e.a());
                            obj8 = fdciVar3.a;
                            if (obj8 != null) {
                            }
                            return fctx.a;
                        } finally {
                            feavVar16.d();
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } finally {
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(final orr orrVar, final oxh oxhVar, fcxy fcxyVar) throws Throwable {
        if (orrVar.ordinal() == 0) {
            Object objC = c(fcxyVar);
            return objC == fcyl.a ? objC : fctx.a;
        }
        if (oxhVar == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        oql oqlVar = this.e;
        orrVar.getClass();
        if (orrVar == orr.b || orrVar == orr.c) {
            oqlVar.a.a(null, new fdat() { // from class: oqi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    oqj oqjVar = (oqj) obj;
                    oqj oqjVar2 = (oqj) obj2;
                    oqjVar.getClass();
                    oqjVar2.getClass();
                    orr orrVar2 = orrVar;
                    oxh oxhVar2 = oxhVar;
                    if (orrVar2 == orr.b) {
                        oqjVar.a(oxhVar2);
                    } else {
                        oqjVar2.a(oxhVar2);
                    }
                    return fctx.a;
                }
            });
            return fctx.a;
        }
        Objects.toString(orrVar);
        throw new IllegalArgumentException("invalid load type for reset: ".concat(orrVar.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(otw otwVar, orr orrVar, fcxy fcxyVar) {
        orz orzVar = otwVar.j;
        orp orpVarA = orzVar.a(orrVar);
        orn ornVar = orn.a;
        if (!fdbq.f(orpVarA, ornVar)) {
            orzVar.d(orrVar, ornVar);
            Object objA = this.g.a(new ose(orzVar.b()), fcxyVar);
            if (objA == fcyl.a) {
                return objA;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        this.k.t(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(fdjx fdjxVar) {
        if (this.b.f != Integer.MIN_VALUE) {
            fdil.d(fdjxVar, null, null, new otp(this, null), 3);
        }
        fdil.d(fdjxVar, null, null, new otq(this, null), 3);
        fdil.d(fdjxVar, null, null, new otr(this, null), 3);
    }
}
