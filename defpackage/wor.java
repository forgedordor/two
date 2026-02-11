package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wor implements woh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl");
    public final bxno b;
    public final doht c;
    public final aptx d;
    public final ajlv e;
    private final fdjx f;
    private final fdjx g;
    private final fcyh h;
    private final fduj i;
    private final Conversation j;
    private final wms k;
    private final aqht l;
    private final aqzg m;
    private final ains n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wor(fdjx fdjxVar, fdjx fdjxVar2, fcyh fcyhVar, bxno bxnoVar, fduj fdujVar, Conversation conversation, doht dohtVar, aptx aptxVar, ajlv ajlvVar, wms wmsVar, aqht aqhtVar, aqzg aqzgVar, ains ainsVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcyhVar.getClass();
        bxnoVar.getClass();
        fdujVar.getClass();
        conversation.getClass();
        aptxVar.getClass();
        aqzgVar.getClass();
        ainsVar.getClass();
        this.f = fdjxVar;
        this.g = fdjxVar2;
        this.h = fcyhVar;
        this.b = bxnoVar;
        this.i = fdujVar;
        this.j = conversation;
        this.c = dohtVar;
        this.d = aptxVar;
        this.e = ajlvVar;
        this.k = wmsVar;
        this.l = aqhtVar;
        this.m = aqzgVar;
        this.n = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.woh
    public final vvr a(vvr vvrVar) {
        vvq vvqVar;
        athh athhVar;
        vvrVar.getClass();
        if (!this.d.a() || (athhVar = (vvqVar = vvrVar.b).b) == null) {
            auvw.k(this.f, null, null, new woj(vvrVar, this, null), 3);
            return vvrVar;
        }
        auvw.k(this.g, null, null, new woi(athhVar, this, null), 3);
        return this.l.a() ? vvr.b(vvrVar, vvq.a(vvqVar, athg.c(), null, null, null, 61)) : vvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.woh
    public final Object b(vvr vvrVar, boolean z, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.h), new wom(null, this, vvrVar, z), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.woh
    public final Object c(vvr vvrVar) {
        auvw.k(this.f, null, null, new won(vvrVar, this, null), 3);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        wok wokVar;
        if (fcxyVar instanceof wok) {
            wokVar = (wok) fcxyVar;
            int i = wokVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wokVar.c = i - Integer.MIN_VALUE;
            } else {
                wokVar = new wok(this, fcxyVar);
            }
        }
        Object objA = wokVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wokVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.i;
            wokVar.c = 1;
            objA = fdtc.a(fdujVar, wokVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        wab wabVar = objA instanceof wab ? (wab) objA : null;
        return (wabVar == null || !wabVar.p()) ? "video/avc" : "video/hevc";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        wol wolVar;
        if (fcxyVar instanceof wol) {
            wolVar = (wol) fcxyVar;
            int i = wolVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wolVar.c = i - Integer.MIN_VALUE;
            } else {
                wolVar = new wol(this, fcxyVar);
            }
        }
        Object objA = wolVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wolVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.i;
            wolVar.c = 1;
            objA = fdtc.a(fdujVar, wolVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        wab wabVar = objA instanceof wab ? (wab) objA : null;
        return new Long(wabVar != null ? wabVar.e() : 104857600L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(vvr vvrVar, fcxy fcxyVar) {
        if (vvt.e(vvrVar)) {
            return i(fcxyVar);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(vvr vvrVar, boolean z, fcxy fcxyVar) throws Throwable {
        woo wooVar;
        vvr vvrVar2;
        Object obj;
        boolean z2;
        ajlk ajlkVar;
        String str;
        String str2;
        vvr vvrVar3;
        doht dohtVar;
        Object objE;
        wms wmsVar;
        vvr vvrVar4;
        boolean z3;
        Object obj2;
        vvr vvrVar5;
        Object objA;
        vvr vvrVar6;
        wno wnoVar;
        amsv amsvVar;
        boolean zE;
        Object objE2;
        ajlv ajlvVar;
        Object obj3;
        String str3;
        String str4;
        Object objD;
        ajlk ajlkVar2;
        boolean z4;
        wno wnoVar2;
        boolean z5;
        vvr vvrVar7;
        ajlv ajlvVar2;
        long j;
        wno wnoVar3;
        vvr vvrVar8;
        if (fcxyVar instanceof woo) {
            wooVar = (woo) fcxyVar;
            int i = wooVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                wooVar.j = i - Integer.MIN_VALUE;
            } else {
                wooVar = new woo(this, fcxyVar);
            }
        }
        woo wooVar2 = wooVar;
        Object objA2 = wooVar2.h;
        Object obj4 = fcyl.a;
        switch (wooVar2.j) {
            case 0:
                fctl.b(objA2);
                eiju eijuVarB = this.j.h().b();
                eijuVarB.getClass();
                vvrVar2 = vvrVar;
                wooVar2.k = vvrVar2;
                wooVar2.e = z;
                wooVar2.j = 1;
                Object objC = fdxs.c(eijuVarB, wooVar2);
                if (objC != obj4) {
                    obj = objC;
                    z2 = z;
                    ajlkVar = (ajlk) obj;
                    try {
                        wms wmsVar2 = this.k;
                        wmu wmuVar = wmv.a;
                        dohtVar = this.c;
                        wooVar2.k = vvrVar2;
                        wooVar2.a = ajlkVar;
                        wooVar2.b = wmsVar2;
                        wooVar2.c = vvrVar2;
                        wooVar2.d = wmuVar;
                        wooVar2.l = dohtVar;
                        wooVar2.e = z2;
                        wooVar2.j = 2;
                        objE = e(wooVar2);
                        if (objE != obj4) {
                            wmsVar = wmsVar2;
                            vvrVar4 = vvrVar2;
                            z3 = z2;
                            obj2 = objE;
                            vvrVar5 = vvrVar4;
                            try {
                                wmv wmvVarB = wmu.b(dohtVar, (Long) obj2, true);
                                wooVar2.k = vvrVar4;
                                wooVar2.a = ajlkVar;
                                wooVar2.b = null;
                                wooVar2.c = null;
                                wooVar2.d = null;
                                wooVar2.l = null;
                                wooVar2.e = z3;
                                wooVar2.j = 3;
                                objA = wmsVar.a(vvrVar5, wmvVarB, null, wooVar2);
                                if (objA != obj4) {
                                    vvrVar6 = vvrVar4;
                                    try {
                                        wnoVar = (wno) objA;
                                        if (this.m.a() && ajlkVar.h() == null) {
                                            ekrw ekrwVarJ = a.j();
                                            ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                                            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl", "startProcessingPipeline", 176, "DraftAttachmentPostProcessorImpl.kt")).q("Self identity is null in draft attachment post processor. This should not happen.");
                                            this.n.c("Rcs.Files.Transfer.Outgoing.SelfNotPresentInDraft.Count");
                                        }
                                        ajlv ajlvVar3 = this.e;
                                        amsvVar = wnoVar.a;
                                        zE = vvt.e(vvrVar6);
                                        wooVar2.k = vvrVar6;
                                        wooVar2.a = ajlkVar;
                                        wooVar2.b = wnoVar;
                                        wooVar2.c = ajlvVar3;
                                        wooVar2.d = amsvVar;
                                        wooVar2.e = z3;
                                        wooVar2.f = zE;
                                        wooVar2.j = 4;
                                        objE2 = e(wooVar2);
                                        if (objE2 != obj4) {
                                            ajlvVar = ajlvVar3;
                                            obj3 = objE2;
                                            str3 = "startProcessingPipeline";
                                            str4 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                                            long jLongValue = ((Number) obj3).longValue();
                                            wooVar2.k = vvrVar6;
                                            wooVar2.a = ajlkVar;
                                            wooVar2.b = wnoVar;
                                            wooVar2.c = ajlvVar;
                                            wooVar2.d = amsvVar;
                                            wooVar2.e = z3;
                                            wooVar2.f = zE;
                                            wooVar2.g = jLongValue;
                                            wooVar2.j = 5;
                                            objD = d(wooVar2);
                                            if (objD != obj4) {
                                                ajlkVar2 = ajlkVar;
                                                z4 = z3;
                                                wnoVar2 = wnoVar;
                                                z5 = zE;
                                                vvrVar7 = vvrVar6;
                                                ajlvVar2 = ajlvVar;
                                                j = jLongValue;
                                                ajlkVar2.getClass();
                                                wooVar2.k = vvrVar7;
                                                wooVar2.a = wnoVar2;
                                                wooVar2.b = null;
                                                wooVar2.c = null;
                                                wooVar2.d = null;
                                                wooVar2.j = 6;
                                                objA2 = ajlvVar2.a(amsvVar, z4, z5, j, (String) objD, ajlkVar2, wooVar2);
                                                if (objA2 != obj4) {
                                                    wnoVar3 = wnoVar2;
                                                    vvrVar8 = vvrVar7;
                                                    athh athhVar = (athh) objA2;
                                                    ekrw ekrwVarH = a.h();
                                                    ekrwVarH.X(eksq.a, "BugleComposeRow2");
                                                    ekrd ekrdVar = (ekrd) ekrwVarH;
                                                    ekrdVar.X(coie.j, athhVar);
                                                    ((ekrd) ekrdVar.h(str4, str3, 188, "DraftAttachmentPostProcessorImpl.kt")).q("Updating processed attachment.");
                                                    return vvr.b(vvrVar8, vvq.a(vvrVar8.b, athhVar, !(vvrVar8.a instanceof doav) ? wnoVar3.a.e() : vvrVar8.b.c, null, null, 57));
                                                }
                                            }
                                        }
                                    } catch (wmt e) {
                                        e = e;
                                        str = "startProcessingPipeline";
                                        str2 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                                        vvrVar3 = vvrVar6;
                                        ekrw ekrwVarJ2 = a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleComposeRow2");
                                        ((ekrd) ((ekrd) ekrwVarJ2).g(e).h(str2, str, 167, "DraftAttachmentPostProcessorImpl.kt")).q("Failed to convert attachment for processing.");
                                        return vvrVar3;
                                    }
                                }
                            } catch (wmt e2) {
                                e = e2;
                                str = "startProcessingPipeline";
                                str2 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                                vvrVar3 = vvrVar4;
                                ekrw ekrwVarJ22 = a.j();
                                ekrwVarJ22.X(eksq.a, "BugleComposeRow2");
                                ((ekrd) ((ekrd) ekrwVarJ22).g(e).h(str2, str, 167, "DraftAttachmentPostProcessorImpl.kt")).q("Failed to convert attachment for processing.");
                                return vvrVar3;
                            }
                        }
                    } catch (wmt e3) {
                        e = e3;
                        str = "startProcessingPipeline";
                        str2 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                        vvrVar3 = vvrVar2;
                        ekrw ekrwVarJ222 = a.j();
                        ekrwVarJ222.X(eksq.a, "BugleComposeRow2");
                        ((ekrd) ((ekrd) ekrwVarJ222).g(e).h(str2, str, 167, "DraftAttachmentPostProcessorImpl.kt")).q("Failed to convert attachment for processing.");
                        return vvrVar3;
                    }
                }
                return obj4;
            case 1:
                obj = objA2;
                z2 = wooVar2.e;
                vvrVar2 = wooVar2.k;
                fctl.b(obj);
                ajlkVar = (ajlk) obj;
                wms wmsVar22 = this.k;
                wmu wmuVar2 = wmv.a;
                dohtVar = this.c;
                wooVar2.k = vvrVar2;
                wooVar2.a = ajlkVar;
                wooVar2.b = wmsVar22;
                wooVar2.c = vvrVar2;
                wooVar2.d = wmuVar2;
                wooVar2.l = dohtVar;
                wooVar2.e = z2;
                wooVar2.j = 2;
                objE = e(wooVar2);
                if (objE != obj4) {
                }
                return obj4;
            case 2:
                boolean z6 = wooVar2.e;
                doht dohtVar2 = wooVar2.l;
                vvr vvrVar9 = (vvr) wooVar2.c;
                wms wmsVar3 = (wms) wooVar2.b;
                ajlk ajlkVar3 = (ajlk) wooVar2.a;
                vvr vvrVar10 = wooVar2.k;
                try {
                    fctl.b(objA2);
                    vvrVar5 = vvrVar9;
                    ajlkVar = ajlkVar3;
                    wmsVar = wmsVar3;
                    vvrVar4 = vvrVar10;
                    dohtVar = dohtVar2;
                    z3 = z6;
                    obj2 = objA2;
                    wmv wmvVarB2 = wmu.b(dohtVar, (Long) obj2, true);
                    wooVar2.k = vvrVar4;
                    wooVar2.a = ajlkVar;
                    wooVar2.b = null;
                    wooVar2.c = null;
                    wooVar2.d = null;
                    wooVar2.l = null;
                    wooVar2.e = z3;
                    wooVar2.j = 3;
                    objA = wmsVar.a(vvrVar5, wmvVarB2, null, wooVar2);
                    if (objA != obj4) {
                    }
                    return obj4;
                } catch (wmt e4) {
                    e = e4;
                    vvrVar3 = vvrVar10;
                    str = "startProcessingPipeline";
                    str2 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                    ekrw ekrwVarJ2222 = a.j();
                    ekrwVarJ2222.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ((ekrd) ekrwVarJ2222).g(e).h(str2, str, 167, "DraftAttachmentPostProcessorImpl.kt")).q("Failed to convert attachment for processing.");
                    return vvrVar3;
                }
            case 3:
                boolean z7 = wooVar2.e;
                ajlk ajlkVar4 = (ajlk) wooVar2.a;
                vvrVar3 = wooVar2.k;
                try {
                    fctl.b(objA2);
                    ajlkVar = ajlkVar4;
                    vvrVar6 = vvrVar3;
                    z3 = z7;
                    objA = objA2;
                    wnoVar = (wno) objA;
                    if (this.m.a()) {
                        ekrw ekrwVarJ3 = a.j();
                        ekrwVarJ3.X(eksq.a, "BugleComposeRow2");
                        ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl", "startProcessingPipeline", 176, "DraftAttachmentPostProcessorImpl.kt")).q("Self identity is null in draft attachment post processor. This should not happen.");
                        this.n.c("Rcs.Files.Transfer.Outgoing.SelfNotPresentInDraft.Count");
                        break;
                    }
                    ajlv ajlvVar32 = this.e;
                    amsvVar = wnoVar.a;
                    zE = vvt.e(vvrVar6);
                    wooVar2.k = vvrVar6;
                    wooVar2.a = ajlkVar;
                    wooVar2.b = wnoVar;
                    wooVar2.c = ajlvVar32;
                    wooVar2.d = amsvVar;
                    wooVar2.e = z3;
                    wooVar2.f = zE;
                    wooVar2.j = 4;
                    objE2 = e(wooVar2);
                    if (objE2 != obj4) {
                    }
                    return obj4;
                } catch (wmt e5) {
                    e = e5;
                    str = "startProcessingPipeline";
                    str2 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                    ekrw ekrwVarJ22222 = a.j();
                    ekrwVarJ22222.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ((ekrd) ekrwVarJ22222).g(e).h(str2, str, 167, "DraftAttachmentPostProcessorImpl.kt")).q("Failed to convert attachment for processing.");
                    return vvrVar3;
                }
            case 4:
                boolean z8 = wooVar2.f;
                z3 = wooVar2.e;
                amsvVar = (amsv) wooVar2.d;
                ajlv ajlvVar4 = (ajlv) wooVar2.c;
                wnoVar = (wno) wooVar2.b;
                ajlk ajlkVar5 = (ajlk) wooVar2.a;
                vvrVar6 = wooVar2.k;
                fctl.b(objA2);
                ajlvVar = ajlvVar4;
                ajlkVar = ajlkVar5;
                zE = z8;
                obj3 = objA2;
                str3 = "startProcessingPipeline";
                str4 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                long jLongValue2 = ((Number) obj3).longValue();
                wooVar2.k = vvrVar6;
                wooVar2.a = ajlkVar;
                wooVar2.b = wnoVar;
                wooVar2.c = ajlvVar;
                wooVar2.d = amsvVar;
                wooVar2.e = z3;
                wooVar2.f = zE;
                wooVar2.g = jLongValue2;
                wooVar2.j = 5;
                objD = d(wooVar2);
                if (objD != obj4) {
                }
                return obj4;
            case 5:
                long j2 = wooVar2.g;
                z5 = wooVar2.f;
                boolean z9 = wooVar2.e;
                amsv amsvVar2 = (amsv) wooVar2.d;
                ajlv ajlvVar5 = (ajlv) wooVar2.c;
                wno wnoVar4 = (wno) wooVar2.b;
                ajlk ajlkVar6 = (ajlk) wooVar2.a;
                vvr vvrVar11 = wooVar2.k;
                fctl.b(objA2);
                str4 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                vvrVar7 = vvrVar11;
                objD = objA2;
                str3 = "startProcessingPipeline";
                wnoVar2 = wnoVar4;
                ajlkVar2 = ajlkVar6;
                z4 = z9;
                amsvVar = amsvVar2;
                j = j2;
                ajlvVar2 = ajlvVar5;
                ajlkVar2.getClass();
                wooVar2.k = vvrVar7;
                wooVar2.a = wnoVar2;
                wooVar2.b = null;
                wooVar2.c = null;
                wooVar2.d = null;
                wooVar2.j = 6;
                objA2 = ajlvVar2.a(amsvVar, z4, z5, j, (String) objD, ajlkVar2, wooVar2);
                if (objA2 != obj4) {
                }
                return obj4;
            case 6:
                wnoVar3 = (wno) wooVar2.a;
                vvrVar8 = wooVar2.k;
                fctl.b(objA2);
                str3 = "startProcessingPipeline";
                str4 = "com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl";
                athh athhVar2 = (athh) objA2;
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleComposeRow2");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(coie.j, athhVar2);
                ((ekrd) ekrdVar2.h(str4, str3, 188, "DraftAttachmentPostProcessorImpl.kt")).q("Updating processed attachment.");
                if (!(vvrVar8.a instanceof doav)) {
                }
                return vvr.b(vvrVar8, vvq.a(vvrVar8.b, athhVar2, !(vvrVar8.a instanceof doav) ? wnoVar3.a.e() : vvrVar8.b.c, null, null, 57));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        wop wopVar;
        if (fcxyVar instanceof wop) {
            wopVar = (wop) fcxyVar;
            int i = wopVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wopVar.c = i - Integer.MIN_VALUE;
            } else {
                wopVar = new wop(this, fcxyVar);
            }
        }
        Object objA = wopVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wopVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.i;
            wopVar.c = 1;
            objA = fdtc.a(fdujVar, wopVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        wab wabVar = objA instanceof wab ? (wab) objA : null;
        return Boolean.valueOf(wabVar != null && wabVar.k());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        woq woqVar;
        if (fcxyVar instanceof woq) {
            woqVar = (woq) fcxyVar;
            int i = woqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                woqVar.c = i - Integer.MIN_VALUE;
            } else {
                woqVar = new woq(this, fcxyVar);
            }
        }
        Object objA = woqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = woqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.i;
            woqVar.c = 1;
            objA = fdtc.a(fdujVar, woqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        wab wabVar = objA instanceof wab ? (wab) objA : null;
        return Boolean.valueOf(wabVar != null && wabVar.l());
    }
}
