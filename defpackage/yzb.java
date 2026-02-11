package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yzb extends fcyz implements fdaz {
    int a;
    /* synthetic */ boolean b;
    /* synthetic */ boolean c;
    /* synthetic */ Object d;
    /* synthetic */ int e;
    /* synthetic */ Object f;
    /* synthetic */ boolean g;
    /* synthetic */ boolean h;
    final /* synthetic */ zaa i;
    final /* synthetic */ yyq j;
    final /* synthetic */ fduf k;
    final /* synthetic */ Long l;
    final /* synthetic */ fdce m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yzb(zaa zaaVar, yyq yyqVar, fduf fdufVar, Long l, fdce fdceVar, fcxy fcxyVar) {
        super(8, fcxyVar);
        this.i = zaaVar;
        this.j = yyqVar;
        this.k = fdufVar;
        this.l = l;
        this.m = fdceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: zaa */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191 A[PHI: r1 r2 r4
      0x0191: PHI (r1v26 boolean) = (r1v23 boolean), (r1v23 boolean), (r1v27 boolean) binds: [B:55:0x0184, B:57:0x018a, B:69:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r2v21 boolean) = (r2v20 boolean), (r2v20 boolean), (r2v22 boolean) binds: [B:55:0x0184, B:57:0x018a, B:69:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x0191: PHI (r4v19 int) = (r4v18 int), (r4v18 int), (r4v20 int) binds: [B:55:0x0184, B:57:0x018a, B:69:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bf  */
    /* JADX WARN: Type inference failed for: r10v0, types: [dktt, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcsu fcsuVar;
        Object obj2;
        String str;
        Object objA;
        int i;
        boolean z;
        boolean z2;
        Object objA2;
        Object objD;
        dnwx dnwxVar;
        anho anhoVarC;
        boolean z3;
        boolean z4;
        anho anhoVar;
        int i2;
        aoer aoerVar;
        angr angrVar;
        anhj anhjVarB;
        angr angrVar2;
        fcyl fcylVar = fcyl.a;
        int i3 = this.a;
        if (i3 == 0) {
            fctl.b(obj);
            boolean z5 = this.b;
            boolean z6 = this.c;
            ?? r10 = this.d;
            int i4 = this.e;
            Object obj3 = this.f;
            boolean z7 = this.g;
            boolean z8 = this.h;
            zaa zaaVar = this.i;
            fcsu fcsuVar2 = zaaVar.l;
            if (((Boolean) fcsuVar2.b()).booleanValue()) {
                fcsuVar = fcsuVar2;
                obj2 = obj3;
                str = "invokeSuspend";
                if (!zaaVar.i(this.j, z6, z5, r10, this.k, false)) {
                    return null;
                }
            } else {
                fcsuVar = fcsuVar2;
                obj2 = obj3;
                str = "invokeSuspend";
                if (r10 != 0 && !(r10 instanceof aaam)) {
                    zaaVar.g(this.k, false, this.l);
                    ekrw ekrwVarE = zaa.a.e();
                    ekrwVarE.X(eksq.a, "BugleReactions");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl$createUiDataFlow$1", str, 309, "ReactionsBarPopupUiAdapterImpl.kt")).q("Reaction bar not displayed because another popup is open");
                    return null;
                }
                if (!z5) {
                    ekrw ekrwVarE2 = zaa.a.e();
                    ekrwVarE2.X(eksq.a, "BugleReactions");
                    ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl$createUiDataFlow$1", str, 318, "ReactionsBarPopupUiAdapterImpl.kt")).q("Reaction bar not displayed because replying to the selected message is not allowed");
                    return null;
                }
                if (z6) {
                    ekrw ekrwVarE3 = zaa.a.e();
                    ekrwVarE3.X(eksq.a, "BugleReactions");
                    ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl$createUiDataFlow$1", str, 325, "ReactionsBarPopupUiAdapterImpl.kt")).q("Reaction bar not displayed because it is in dismissed state");
                    return null;
                }
            }
            MessageId messageId = zaaVar.q;
            yyq yyqVar = this.j;
            ajlt ajltVar = yyqVar.a;
            if (!fdbq.f(messageId, ajltVar.b())) {
                ekrw ekrwVarJ = zaa.a.j();
                ekrwVarJ.X(eksq.a, "BugleReactions");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl$createUiDataFlow$1", str, 336, "ReactionsBarPopupUiAdapterImpl.kt")).q("Reaction bar not displayed because the selected message is not the expected one");
                return null;
            }
            ekrw ekrwVarE4 = zaa.a.e();
            ekrwVarE4.X(eksq.a, "BugleReactions");
            ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl$createUiDataFlow$1", str, 340, "ReactionsBarPopupUiAdapterImpl.kt")).q("Creating Reaction Bar uiData");
            if (obj2 != null) {
                zaaVar.f(ajltVar).set(5, anhp.b((dnvg) obj2));
            }
            fdce fdceVar = this.m;
            if (!fdceVar.a) {
                zaaVar.g.f(this.l);
                if (crbf.e() && z7 && !z8 && (dnwxVar = zaaVar.o) != null) {
                    dnwxVar.c(dnwy.a);
                }
            }
            fdceVar.a = true;
            if (((Boolean) fcsuVar.b()).booleanValue()) {
                this.d = null;
                this.e = i4;
                this.b = z7;
                this.c = z8;
                this.a = 1;
                objD = zaaVar.d(yyqVar, this);
                if (objD == fcylVar) {
                    return fcylVar;
                }
                i = i4;
                z = z7;
                z2 = z8;
                anhoVarC = (anho) objD;
                z3 = z2;
                z4 = z;
                anhoVar = anhoVarC;
                i2 = i;
            } else if (zaaVar.j.a()) {
                fdpl fdplVar = zaaVar.d;
                this.d = null;
                this.e = i4;
                this.b = z7;
                this.c = z8;
                this.a = 2;
                objA2 = fdtc.a(fdplVar, this);
                if (objA2 == fcylVar) {
                    return fcylVar;
                }
                i = i4;
                z = z7;
                z2 = z8;
                aoerVar = (aoer) objA2;
                if (aoerVar != null) {
                    anhoVarC = angrVar.c(aoerVar);
                    z3 = z2;
                    z4 = z;
                    anhoVar = anhoVarC;
                    i2 = i;
                }
                z3 = z2;
                z4 = z;
                i2 = i;
                anhoVar = null;
            } else {
                fdpl fdplVar2 = zaaVar.d;
                this.d = null;
                this.e = i4;
                this.b = z7;
                this.c = z8;
                this.a = 3;
                objA = fdtc.a(fdplVar2, this);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                i = i4;
                z = z7;
                z2 = z8;
                aoer aoerVar2 = (aoer) objA;
                if (aoerVar2 != null) {
                    if (anhjVarB == null) {
                    }
                }
            }
        } else if (i3 == 1) {
            z2 = this.c;
            z = this.b;
            int i5 = this.e;
            fctl.b(obj);
            i = i5;
            objD = obj;
            anhoVarC = (anho) objD;
            z3 = z2;
            z4 = z;
            anhoVar = anhoVarC;
            i2 = i;
        } else if (i3 != 2) {
            z2 = this.c;
            z = this.b;
            int i6 = this.e;
            fctl.b(obj);
            i = i6;
            objA = obj;
            aoer aoerVar22 = (aoer) objA;
            anhjVarB = (aoerVar22 != null || (angrVar2 = this.j.d) == null) ? null : angrVar2.b(aoerVar22);
            if (anhjVarB == null) {
                z3 = z2;
                z4 = z;
                i2 = i;
                anhoVar = new anho(anhjVarB, null);
            } else {
                z3 = z2;
                z4 = z;
                i2 = i;
                anhoVar = null;
            }
        } else {
            z2 = this.c;
            z = this.b;
            int i7 = this.e;
            fctl.b(obj);
            i = i7;
            objA2 = obj;
            aoerVar = (aoer) objA2;
            if (aoerVar != null && (angrVar = this.j.d) != null) {
                anhoVarC = angrVar.c(aoerVar);
                z3 = z2;
                z4 = z;
                anhoVar = anhoVarC;
                i2 = i;
            }
            z3 = z2;
            z4 = z;
            i2 = i;
            anhoVar = null;
        }
        zaa zaaVar2 = this.i;
        yyq yyqVar2 = this.j;
        return zaaVar2.b(yyqVar2, this.k, this.l, anhoVar, zaaVar2.c(anhoVar != null ? anhoVar.a : null, yyqVar2.a), i2, z4, z3, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaz
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj4).intValue();
        boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj7).booleanValue();
        yzb yzbVar = new yzb(this.i, this.j, this.k, this.l, this.m, (fcxy) obj8);
        yzbVar.b = zBooleanValue;
        yzbVar.c = zBooleanValue2;
        yzbVar.d = (dktt) obj3;
        yzbVar.e = iIntValue;
        yzbVar.f = (dnvg) obj5;
        yzbVar.g = zBooleanValue3;
        yzbVar.h = zBooleanValue4;
        return yzbVar.b(fctx.a);
    }
}
