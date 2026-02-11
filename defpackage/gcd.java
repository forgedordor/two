package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gcd implements fdat {
    final /* synthetic */ egc a;
    final /* synthetic */ fdat b;
    final /* synthetic */ fdat c;
    final /* synthetic */ fdat d;
    final /* synthetic */ long e;
    final /* synthetic */ fdat f;
    final /* synthetic */ long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gcd(egc egcVar, fdat fdatVar, fdat fdatVar2, fdat fdatVar3, long j, fdat fdatVar4, long j2) {
        this.a = egcVar;
        this.b = fdatVar;
        this.c = fdatVar2;
        this.d = fdatVar3;
        this.e = j;
        this.f = fdatVar4;
        this.g = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0195  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        fdae fdaeVar;
        ico icoVar;
        boolean z;
        int iA;
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (hmlVar.J((iIntValue & 3) != 2, iIntValue & 1)) {
            dew dewVarB = gpg.b(6, hmlVar);
            dew dewVarB2 = gpg.b(5, hmlVar);
            dew dewVarB3 = gpg.b(2, hmlVar);
            dew dewVarB4 = gpg.b(4, hmlVar);
            ico icoVar2 = ics.e;
            ics icsVarC = efy.c(egq.q(icoVar2, 0.0f, 32.0f, 1), this.a);
            Object objF = hmlVar.f();
            if (objF == hmk.a) {
                objF = new gcl();
                hmlVar.y(objF);
            }
            fdat fdatVar = this.b;
            fdat fdatVar2 = this.c;
            fdat fdatVar3 = this.d;
            long j = this.e;
            fdat fdatVar4 = this.f;
            long j2 = this.g;
            gcl gclVar = (gcl) objF;
            int iA2 = hmg.a(hmlVar);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icsVarC);
            fdae fdaeVar2 = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar2);
            } else {
                hmlVar.z();
            }
            fdat fdatVar5 = jbb.e;
            hsk.b(hmlVar, gclVar, fdatVar5);
            fdat fdatVar6 = jbb.d;
            hsk.b(hmlVar, hxiVarN, fdatVar6);
            fdat fdatVar7 = jbb.f;
            if (hmlVar.H()) {
                fdaeVar = fdaeVar2;
            } else {
                fdaeVar = fdaeVar2;
                if (!fdbq.f(hmlVar.f(), Integer.valueOf(iA2))) {
                }
                fdat fdatVar8 = jbb.c;
                hsk.b(hmlVar, icsVarB, fdatVar8);
                ics icsVarA = iwa.a(icoVar2, "leadingIcon");
                if (fdatVar == null || fdatVar2 != null) {
                    icoVar = icoVar2;
                    z = true;
                } else {
                    icoVar = icoVar2;
                    z = false;
                }
                ibx ibxVar = ibw.j;
                ico icoVar3 = icoVar;
                fdae fdaeVar3 = fdaeVar;
                cye.b(z, icsVarA, dae.j(dewVarB3, ibxVar, 12).a(dae.l(dewVarB, 2)), dae.p(dewVarB4, ibxVar, 12).a(dae.m(dewVarB2, 2)), null, hxe.d(687705959, new gcb(fdatVar, fdatVar2, j), hmlVar), hmlVar, 196656, 16);
                ics icsVarA2 = iwa.a(icoVar3, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                int i = gcj.a;
                ics icsVarI = efy.i(icsVarA2, 8.0f, 0.0f, 2);
                ixm ixmVarA = egk.a(ecr.a, ibw.n, hmlVar, 54);
                iA = hmg.a(hmlVar);
                hxi hxiVarN2 = hmlVar.N();
                ics icsVarB2 = icj.b(hmlVar, icsVarI);
                hmlVar.M();
                hmlVar.x();
                if (hmlVar.H()) {
                    hmlVar.z();
                } else {
                    hmlVar.j(fdaeVar3);
                }
                hsk.b(hmlVar, ixmVarA, fdatVar5);
                hsk.b(hmlVar, hxiVarN2, fdatVar6);
                if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmlVar.y(numValueOf);
                    hmlVar.h(numValueOf, fdatVar7);
                }
                hsk.b(hmlVar, icsVarB2, fdatVar8);
                fdatVar4.a(hmlVar, 0);
                hmlVar.n();
                ics icsVarA3 = iwa.a(icoVar3, "trailingIcon");
                boolean z2 = fdatVar3 == null;
                ibx ibxVar2 = ibw.l;
                cye.b(z2, icsVarA3, dae.j(dewVarB3, ibxVar2, 12).a(dae.l(dewVarB, 2)), dae.p(dewVarB4, ibxVar2, 12).a(dae.m(dewVarB2, 2)), null, hxe.d(1905252304, new gcc(fdatVar3, j2), hmlVar), hmlVar, 196656, 16);
                hmlVar.n();
            }
            Integer numValueOf2 = Integer.valueOf(iA2);
            hmlVar.y(numValueOf2);
            hmlVar.h(numValueOf2, fdatVar7);
            fdat fdatVar82 = jbb.c;
            hsk.b(hmlVar, icsVarB, fdatVar82);
            ics icsVarA4 = iwa.a(icoVar2, "leadingIcon");
            if (fdatVar == null) {
                icoVar = icoVar2;
                z = true;
                ibx ibxVar3 = ibw.j;
                ico icoVar32 = icoVar;
                fdae fdaeVar32 = fdaeVar;
                cye.b(z, icsVarA4, dae.j(dewVarB3, ibxVar3, 12).a(dae.l(dewVarB, 2)), dae.p(dewVarB4, ibxVar3, 12).a(dae.m(dewVarB2, 2)), null, hxe.d(687705959, new gcb(fdatVar, fdatVar2, j), hmlVar), hmlVar, 196656, 16);
                ics icsVarA22 = iwa.a(icoVar32, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                int i2 = gcj.a;
                ics icsVarI2 = efy.i(icsVarA22, 8.0f, 0.0f, 2);
                ixm ixmVarA2 = egk.a(ecr.a, ibw.n, hmlVar, 54);
                iA = hmg.a(hmlVar);
                hxi hxiVarN22 = hmlVar.N();
                ics icsVarB22 = icj.b(hmlVar, icsVarI2);
                hmlVar.M();
                hmlVar.x();
                if (hmlVar.H()) {
                }
                hsk.b(hmlVar, ixmVarA2, fdatVar5);
                hsk.b(hmlVar, hxiVarN22, fdatVar6);
                if (!hmlVar.H()) {
                    Integer numValueOf3 = Integer.valueOf(iA);
                    hmlVar.y(numValueOf3);
                    hmlVar.h(numValueOf3, fdatVar7);
                    hsk.b(hmlVar, icsVarB22, fdatVar82);
                    fdatVar4.a(hmlVar, 0);
                    hmlVar.n();
                    ics icsVarA32 = iwa.a(icoVar32, "trailingIcon");
                    if (fdatVar3 == null) {
                    }
                    ibx ibxVar22 = ibw.l;
                    cye.b(z2, icsVarA32, dae.j(dewVarB3, ibxVar22, 12).a(dae.l(dewVarB, 2)), dae.p(dewVarB4, ibxVar22, 12).a(dae.m(dewVarB2, 2)), null, hxe.d(1905252304, new gcc(fdatVar3, j2), hmlVar), hmlVar, 196656, 16);
                    hmlVar.n();
                }
            }
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
