package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.emergencysos.EmergencySosConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.time.Instant;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ymr implements yly {
    public final Context a;
    public final yvs b;
    public final afzc c;
    public final fcsu d;
    public final Optional e;
    public final aprc f;
    public final Optional g;
    public final Optional h;
    public final ynd i;
    public final apqq j;
    public final apql k;
    public final arvu l;
    private final efwo m;
    private final cqjk n;
    private final cssf o;
    private final cphv p;
    private final fcsu q;
    private final fcsu r;
    private final Conversation s;
    private final fcsu t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ymr(efwo efwoVar, cqjk cqjkVar, Context context, cssf cssfVar, cphv cphvVar, yvs yvsVar, afzc afzcVar, fcsu fcsuVar, fcsu fcsuVar2, Optional optional, aprc aprcVar, Optional optional2, Optional optional3, ynd yndVar, fcsu fcsuVar3, apqq apqqVar, Conversation conversation, apql apqlVar, fcsu fcsuVar4, arvu arvuVar) {
        efwoVar.getClass();
        cqjkVar.getClass();
        context.getClass();
        cssfVar.getClass();
        afzcVar.getClass();
        fcsuVar.getClass();
        aprcVar.getClass();
        yndVar.getClass();
        fcsuVar3.getClass();
        conversation.getClass();
        apqlVar.getClass();
        fcsuVar4.getClass();
        arvuVar.getClass();
        this.m = efwoVar;
        this.n = cqjkVar;
        this.a = context;
        this.o = cssfVar;
        this.p = cphvVar;
        this.b = yvsVar;
        this.c = afzcVar;
        this.d = fcsuVar;
        this.q = fcsuVar2;
        this.e = optional;
        this.f = aprcVar;
        this.g = optional2;
        this.h = optional3;
        this.i = yndVar;
        this.r = fcsuVar3;
        this.j = apqqVar;
        this.s = conversation;
        this.k = apqlVar;
        this.t = fcsuVar4;
        this.l = arvuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean i(fctc fctcVar) {
        return ((Boolean) fctcVar.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ void k(ymr ymrVar, List list, ajlt ajltVar, boolean z, anlb anlbVar) {
        if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && (z || (((Boolean) ((cczi) crbf.aE.get()).e()).booleanValue() && ajltVar.x()))) {
            list.add(new dkkx(djrr.dS, anlbVar != null ? ymrVar.p(anlbVar, ajltVar) : null, 2));
            return;
        }
        if (ajltVar.w()) {
            list.add(new dkkx(djrr.cj, anlbVar != null ? ymrVar.p(anlbVar, ajltVar) : null, 2));
        } else {
            if (!ymrVar.f.a() || ajltVar.w()) {
                return;
            }
            list.add(new dkkx(djrr.ck, anlbVar != null ? ymrVar.p(anlbVar, ajltVar) : null, 2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl m(ymx ymxVar) {
        return anov.a(ymxVar.a().m());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final djrr n(ajlq ajlqVar) {
        int iOrdinal = ajlqVar.ordinal();
        if (iOrdinal == 0) {
            return djrr.ef;
        }
        if (iOrdinal == 1) {
            return djrr.eg;
        }
        if (iOrdinal == 2) {
            return djrr.dZ;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return djrr.ee;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final djrr o(ajlt ajltVar) {
        if (!(ajltVar.d() instanceof ajmq)) {
            return null;
        }
        ajmc ajmcVarD = ajltVar.d();
        ajmcVarD.getClass();
        ajlq ajlqVarA = ((ajmr) ajmcVarD).a();
        ajlqVarA.getClass();
        return n(ajlqVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String p(anlb anlbVar, ajlt ajltVar) {
        if (anlbVar.b() == 2) {
            return "error";
        }
        if (s() && ykm.u(ajltVar)) {
            return "error";
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String q(String str, ajlt ajltVar, boolean z) {
        return z ? this.a.getString(R.string.message_status_not_sent_satellite_group) : !(ajltVar.g() instanceof amwf) ? this.a.getString(R.string.message_status_not_sent_satellite_media) : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(List list, ajlt ajltVar, anlb anlbVar) {
        list.add(new dkkx(djrr.aZ, p(anlbVar, ajltVar), 2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean s() {
        return ((cljh) ((cliy) this.r.b()).h().c()).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dklq a(ResolvedRecipient resolvedRecipient) {
        return new dklq(new dkrk(((cphz) this.q.b()).c(resolvedRecipient), null, 0, 0, 0.0f, null, 62), new dklp((int) ((Number) this.t.b()).longValue()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dkly b(ymx ymxVar, final boolean z, final boolean z2, final boolean z3, boolean z4, final List list, final anlb anlbVar, final boolean z5) {
        int i;
        final ajlt ajltVarA = ymxVar.a();
        final boolean z6 = this.f.a() && z4;
        final boolean z7 = !z5 || z6 || ykm.v(anlbVar) || ykm.k(anlbVar) || (ykm.r(ajltVarA) && ykm.s(ajltVarA) && z && (!this.k.a() || o(ajltVarA) == djrr.ee)) || ykm.x(ajltVarA);
        fdae fdaeVar = new fdae() { // from class: ymd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:163:0x0420  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0429  */
            /* JADX WARN: Removed duplicated region for block: B:170:0x0437  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01ce  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01e2  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x01f1  */
            /* JADX WARN: Type inference failed for: r16v0 */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v10 */
            /* JADX WARN: Type inference failed for: r16v11 */
            /* JADX WARN: Type inference failed for: r16v12 */
            /* JADX WARN: Type inference failed for: r16v13 */
            /* JADX WARN: Type inference failed for: r16v14 */
            /* JADX WARN: Type inference failed for: r16v4 */
            /* JADX WARN: Type inference failed for: r16v6 */
            /* JADX WARN: Type inference failed for: r16v7 */
            /* JADX WARN: Type inference failed for: r16v8 */
            /* JADX WARN: Type inference failed for: r16v9 */
            /* JADX WARN: Type inference failed for: r4v61 */
            /* JADX WARN: Type inference failed for: r4v62 */
            /* JADX WARN: Type inference failed for: r4v80 */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws Resources.NotFoundException {
                boolean z8;
                boolean z9;
                boolean z10;
                ?? r16;
                ajlt ajltVar = ajltVarA;
                if (ajltVar instanceof ajmy) {
                    return fcvo.a;
                }
                boolean z11 = z7;
                boolean z12 = z2;
                boolean z13 = z3;
                boolean z14 = z6;
                boolean z15 = z5;
                boolean z16 = z;
                final ymr ymrVar = this;
                anlb anlbVar2 = anlbVar;
                fcww fcwwVar = new fcww((byte[]) null);
                fctc fctcVarB = fctd.b(2, new fdae() { // from class: ymc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ymr ymrVar2 = ymrVar;
                        return Boolean.valueOf(ymrVar2.j() ? true : ymrVar2.j.a() ? ymrVar2.i.a() : dhhi.a(ymrVar2.a));
                    }
                });
                if (ykm.k(anlbVar2)) {
                    ymrVar.h(fcwwVar, ajltVar, ymr.i(fctcVarB), z16, anlbVar2);
                    if (!z15 || z14) {
                        ymr.k(ymrVar, fcwwVar, ajltVar, z13, anlbVar2);
                    }
                    ymrVar.g(fcwwVar, ajltVar, z12, z11);
                } else {
                    if (((Boolean) ymrVar.d.b()).booleanValue() && ykm.p(ajltVar)) {
                        String string = ymrVar.a.getResources().getString(R.string.message_edited);
                        string.getClass();
                        fcwwVar.add(new dklv(string, null, null, false, null, null, false, false, 254));
                    }
                    if (!z15) {
                        z8 = false;
                    } else if (z14) {
                        z8 = true;
                        z14 = true;
                    } else {
                        z10 = true;
                        z9 = false;
                        if ((ymrVar.j() || !ykm.q(ajltVar)) && !(ymrVar.l.a() && (ajltVar.g() instanceof amtr))) {
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            r16 = 0;
                            if (ymrVar.f.a()) {
                                if (ykm.x(ajltVar) && !ykm.u(ajltVar)) {
                                    if (z10) {
                                        if (z9 || ykm.k(anlbVar2) || ykm.v(anlbVar2)) {
                                        }
                                        if (ykm.v(anlbVar2)) {
                                            String string2 = ymrVar.a.getResources().getString(R.string.link_to_settings);
                                            string2.getClass();
                                            fcwwVar.add(new dklv(string2, new fdae() { // from class: ymj
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdae
                                                public final Object invoke() {
                                                    ymrVar.c.h(agfb.a);
                                                    return fctx.a;
                                                }
                                            }, null, false, null, null, false, false, 252));
                                        }
                                    } else {
                                        fcwwVar.add(new dkkw(null));
                                    }
                                    fcwwVar.add(new dklv(ajltVar.s(), null, null, false, null, null, false, false, 254));
                                    if (ykm.v(anlbVar2)) {
                                    }
                                }
                            } else if (ykm.r(ajltVar) && ykm.x(ajltVar) && !ykm.u(ajltVar) && !ykm.o(ajltVar)) {
                                if (!z10 || ykm.k(anlbVar2) || ykm.v(anlbVar2)) {
                                    fcwwVar.add(new dklv(ajltVar.s(), null, null, false, null, null, false, false, 254));
                                }
                                if (ykm.v(anlbVar2)) {
                                    String string3 = ymrVar.a.getResources().getString(R.string.link_to_settings);
                                    string3.getClass();
                                    fcwwVar.add(new dklv(string3, new fdae() { // from class: yma
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            ymrVar.c.h(agfb.a);
                                            return fctx.a;
                                        }
                                    }, null, false, null, null, false, false, 252));
                                }
                            }
                        } else {
                            r16 = 0;
                        }
                        ymrVar.h(fcwwVar, ajltVar, (!ymr.i(fctcVarB) || ykm.u(ajltVar) || (ykm.s(ajltVar) && ykm.w(ajltVar))) ? r16 : true, z16, anlbVar2);
                        boolean zI = ymr.i(fctcVarB);
                        if (ykm.r(ajltVar)) {
                            if (ymrVar.k.a()) {
                                boolean z17 = ajltVar.g() instanceof amwf;
                                ?? r4 = (zI && (ykm.s(ajltVar) || ykm.u(ajltVar))) ? true : r16;
                                if (ykm.s(ajltVar) && z16 && ymr.o(ajltVar) == djrr.ee) {
                                    ajmc ajmcVarD = ajltVar.d();
                                    ajmcVarD.getClass();
                                    ajmw ajmwVarB = ((ajmr) ajmcVarD).b();
                                    ekgb ekgbVarA = ajmwVarB.a();
                                    if (ajmwVarB.b()) {
                                        int i2 = true != z17 ? R.string.message_status_media_seen_by_all : R.string.message_status_seen_by_all;
                                        if (!z10) {
                                            fcwwVar.add(new dkkw(null));
                                        }
                                        String string4 = ymrVar.a.getResources().getString(i2);
                                        string4.getClass();
                                        fcwwVar.add(new dklv(string4, null, null, false, null, null, false, false, 254));
                                    } else {
                                        int i3 = true != z17 ? R.plurals.message_status_media_seen_by_list : R.plurals.message_status_seen_by_list;
                                        if (!z10) {
                                            fcwwVar.add(new dkkw(null));
                                        }
                                        Resources resources = ymrVar.a.getResources();
                                        int size = ekgbVarA.size();
                                        ekgbVarA.getClass();
                                        Object[] objArr = new Object[1];
                                        objArr[r16] = fcva.aF(ekgbVarA, ", ", null, null, new fdap() { // from class: ymh
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj) {
                                                String strX = ((ResolvedRecipient) obj).x(false);
                                                strX.getClass();
                                                String strD = ymrVar.d(strX);
                                                strD.getClass();
                                                return strD;
                                            }
                                        }, 30);
                                        String quantityString = resources.getQuantityString(i3, size, objArr);
                                        quantityString.getClass();
                                        fcwwVar.add(new dklv(quantityString, null, null, true, null, null, false, false, 246));
                                    }
                                } else if (!ykm.s(ajltVar) && (r4 != false || ykm.o(ajltVar))) {
                                    ajmc ajmcVarD2 = ajltVar.d();
                                    if (ajmcVarD2 instanceof amec) {
                                        amec amecVar = (amec) ajmcVarD2;
                                        if (!amecVar.a().b() && (!ykm.u(ajltVar) || !ykm.x(ajltVar))) {
                                            ajlq ajlqVarA = amecVar.a();
                                            ajlqVarA.getClass();
                                            djrr djrrVarN = ymr.n(ajlqVarA);
                                            if (djrrVarN != null) {
                                                fcwwVar.add(new dkkx(djrrVarN, null, 6));
                                            }
                                        }
                                    }
                                }
                            } else if (ykm.s(ajltVar) && z16 && ymr.o(ajltVar) == djrr.ee) {
                                ajmc ajmcVarD3 = ajltVar.d();
                                ajmcVarD3.getClass();
                                ajmw ajmwVarB2 = ((ajmr) ajmcVarD3).b();
                                ekgb ekgbVarA2 = ajmwVarB2.a();
                                if (ajmwVarB2.b()) {
                                    int i4 = true != (ajltVar.g() instanceof amwf) ? R.string.message_status_media_seen_by_all : R.string.message_status_seen_by_all;
                                    fcwwVar.add(new dkkw(null));
                                    String string5 = ymrVar.a.getResources().getString(i4);
                                    string5.getClass();
                                    fcwwVar.add(new dklv(string5, null, null, false, null, null, false, false, 254));
                                } else {
                                    int i5 = true != (ajltVar.g() instanceof amwf) ? R.plurals.message_status_media_seen_by_list : R.plurals.message_status_seen_by_list;
                                    fcwwVar.add(new dkkw(null));
                                    Resources resources2 = ymrVar.a.getResources();
                                    int size2 = ekgbVarA2.size();
                                    ekgbVarA2.getClass();
                                    Object[] objArr2 = new Object[1];
                                    objArr2[r16] = fcva.aF(ekgbVarA2, ", ", null, null, new fdap() { // from class: ymi
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj) {
                                            String strX = ((ResolvedRecipient) obj).x(false);
                                            strX.getClass();
                                            String strD = ymrVar.d(strX);
                                            strD.getClass();
                                            return strD;
                                        }
                                    }, 30);
                                    String quantityString2 = resources2.getQuantityString(i5, size2, objArr2);
                                    quantityString2.getClass();
                                    fcwwVar.add(new dklv(quantityString2, null, null, true, null, null, false, false, 246));
                                }
                            } else if (((ykm.s(ajltVar) || ykm.u(ajltVar)) && zI) || ykm.o(ajltVar)) {
                                ajmc ajmcVarD4 = ajltVar.d();
                                djrr djrrVarO = ymr.o(ajltVar);
                                dkkx dkkxVar = djrrVarO != null ? new dkkx(djrrVarO, null, 6) : null;
                                if (ajmcVarD4 instanceof amec) {
                                    amec amecVar2 = (amec) ajmcVarD4;
                                    if (!amecVar2.a().b()) {
                                        ajlq ajlqVarA2 = amecVar2.a();
                                        ajlqVarA2.getClass();
                                        djrr djrrVarN2 = ymr.n(ajlqVarA2);
                                        if (djrrVarN2 != null) {
                                            fcwwVar.add(new dkkx(djrrVarN2, null, 6));
                                        }
                                    } else if (dkkxVar != null) {
                                        fcwwVar.add(dkkxVar);
                                    }
                                }
                            }
                        }
                        if (z10 || z9) {
                            ymr.k(ymrVar, fcwwVar, ajltVar, z13, anlbVar2);
                        }
                        ymrVar.g(fcwwVar, ajltVar, z12, z11);
                        if (ymrVar.e.isPresent()) {
                            fcwwVar.addAll(list);
                        }
                    }
                    String strE = ymrVar.e(ajltVar);
                    if (strE != null) {
                        fcwwVar.add(new dklv(strE, null, null, false, null, null, false, false, 254));
                    }
                    z9 = z14;
                    z10 = z8;
                    if (ymrVar.j()) {
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        if (ymrVar.f.a()) {
                        }
                        if (ymr.i(fctcVarB)) {
                            ymrVar.h(fcwwVar, ajltVar, (!ymr.i(fctcVarB) || ykm.u(ajltVar) || (ykm.s(ajltVar) && ykm.w(ajltVar))) ? r16 : true, z16, anlbVar2);
                            boolean zI2 = ymr.i(fctcVarB);
                            if (ykm.r(ajltVar)) {
                            }
                            if (z10) {
                                ymr.k(ymrVar, fcwwVar, ajltVar, z13, anlbVar2);
                                ymrVar.g(fcwwVar, ajltVar, z12, z11);
                                if (ymrVar.e.isPresent()) {
                                }
                            }
                        }
                    } else {
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        r16 = 0;
                        if (ymrVar.f.a()) {
                        }
                    }
                }
                return fcva.a(fcwwVar);
            }
        };
        if (z6) {
            i = 1;
        } else {
            ajltVarA.getClass();
            if (!(ajltVarA instanceof ajmy) && ykm.r(ajltVarA)) {
                ajmc ajmcVarD = ajltVarA.d();
                ajmcVarD.getClass();
                if (((ajmr) ajmcVarD).a() == ajlq.ERROR) {
                }
            } else if (!ykm.u(ajltVarA) && !ykm.i(anlbVar)) {
                i = ymxVar.e() ? 2 : 3;
            }
        }
        return new dkkv(fdaeVar, i, new dklx(true, false, false, 6), 1000L);
    }

    /* JADX DEBUG: Class process forced to load method for inline: cphv.b(cphv):java.lang.String */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        ymq ymqVar;
        aoer aoerVar2;
        dkpf dkpfVar;
        if (fcxyVar instanceof ymq) {
            ymqVar = (ymq) fcxyVar;
            int i = ymqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ymqVar.d = i - Integer.MIN_VALUE;
            } else {
                ymqVar = new ymq(this, fcxyVar);
            }
        }
        Object objD = ymqVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ymqVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            cphz cphzVar = (cphz) this.q.b();
            Optional optionalOf = Optional.of(this.m);
            ymqVar.a = aoerVar;
            ymqVar.d = 1;
            objD = cphzVar.d(optionalOf, aoerVar, 1, ymqVar);
            aoerVar2 = aoerVar;
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = ymqVar.a;
            fctl.b(objD);
            aoerVar2 = obj;
        }
        dkpf dkpfVar2 = (dkpf) objD;
        if (dkpfVar2 == null) {
            Uri uriC = aoerVar2.c();
            cphv cphvVar = this.p;
            dkpfVar = new dkpf(uriC, null, cphvVar.a(cphvVar.a.g()), 0, null, 26);
        } else {
            dkpfVar = dkpfVar2;
        }
        return new dklq(new dkrk(dkpfVar, null, 0, 0, 0.0f, null, 62), new dklp((int) ((Number) this.t.b()).longValue()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d(String str) {
        return aqbw.a() ? cssf.a(str) : this.o.d(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e(ajlt ajltVar) {
        Instant instantO;
        if (ykm.u(ajltVar)) {
            return null;
        }
        if (!((Boolean) this.d.b()).booleanValue() || (instantO = ykm.c(ajltVar)) == null) {
            instantO = ajltVar.o();
        }
        return this.n.d(instantO.toEpochMilli()).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List f(ResolvedRecipient resolvedRecipient) {
        String strX = resolvedRecipient.x(true);
        strX.getClass();
        String strD = d(strX);
        strD.getClass();
        List listI = fcva.i(new dklv(strD, null, null, false, ymk.a(resolvedRecipient), null, true, false, 174));
        String strY = resolvedRecipient.y();
        if (strY != null) {
            String strD2 = d(strY);
            strD2.getClass();
            listI.add(new dklv(chsk.a(strD2), null, null, false, ymk.a(resolvedRecipient), null, true, true, 38));
        }
        return listI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(List list, ajlt ajltVar, boolean z, boolean z2) {
        aoer aoerVarB;
        if (z) {
            ajmc ajmcVarD = ajltVar.d();
            if (ajmcVarD instanceof ajmq) {
                aoerVarB = ((ajmq) ajmcVarD).c();
            } else if (!(ajmcVarD instanceof ajlr)) {
                return;
            } else {
                aoerVarB = ((ajlr) ajmcVarD).b();
            }
            String strQ = aoerVarB.q();
            int iA = aoerVarB.a();
            int color = iA == 0 ? this.a.getColor(R.color.sim_icon_text_color) : dlst.a(this.a, iA);
            if (z2) {
                list.add(new dkkw(null));
            }
            list.add(new dklv(strQ, null, null, false, null, Integer.valueOf(color), false, false, 222));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(List list, final ajlt ajltVar, boolean z, boolean z2, final anlb anlbVar) throws Resources.NotFoundException {
        String strQ;
        if (anlbVar != null) {
            String strA = anlbVar.a();
            if (s()) {
                if (!ykm.u(ajltVar) || z2 || !(ajltVar.g() instanceof amwf)) {
                    if (ykm.u(ajltVar)) {
                        r(list, ajltVar, anlbVar);
                        strQ = q(strA, ajltVar, z2);
                    } else if (strA == null) {
                        strA = null;
                    } else if (ykm.j(ajltVar)) {
                        r(list, ajltVar, anlbVar);
                        strQ = q(strA, ajltVar, z2);
                    } else if (z) {
                        list.add(new dkkw(null));
                    }
                    strA = strQ;
                }
                if (strA == null) {
                    return;
                }
            } else {
                if (strA == null) {
                    return;
                }
                if (ykm.k(anlbVar)) {
                    r(list, ajltVar, anlbVar);
                } else if (z) {
                    list.add(new dkkw(null));
                }
            }
            String str = strA;
            if (ykm.h(anlbVar)) {
                String string = this.a.getResources().getString(R.string.message_metatext_premium_sms_options);
                string.getClass();
                list.add(new dklv(string, null, null, false, p(anlbVar, ajltVar), null, false, false, 238));
            } else {
                list.add(new dklv(str, null, null, false, p(anlbVar, ajltVar), null, false, false, 238));
            }
            if (ykm.g(anlbVar)) {
                String string2 = this.a.getResources().getString(R.string.message_metatext_resend);
                string2.getClass();
                list.add(new dklv(string2, new fdae() { // from class: yme
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        this.a.b.a(ajltVar, anlbVar);
                        return fctx.a;
                    }
                }, null, false, p(anlbVar, ajltVar), null, false, false, 236));
                return;
            }
            if (j() || !ykm.i(anlbVar) || (ajltVar.g() instanceof amsv)) {
                return;
            }
            String string3 = this.a.getResources().getString(R.string.message_metatext_check_options);
            string3.getClass();
            list.add(new dklv(string3, new fdae() { // from class: ymf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    this.a.b.a(ajltVar, anlbVar);
                    return fctx.a;
                }
            }, null, false, p(anlbVar, ajltVar), null, false, false, 236));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j() {
        return this.s.d() instanceof EmergencySosConversationId;
    }
}
