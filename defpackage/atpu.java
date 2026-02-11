package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atpu implements atsk {
    public static final /* synthetic */ int a = 0;
    private static final eksp b = eksp.c("BugleGroupManagement");
    private static final aucx c;
    private static final aucx d;
    private static final aucx e;
    private static final aucx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        aucw aucwVar = (aucw) aucx.a.createBuilder();
        aucwVar.copyOnWrite();
        aucx aucxVar = (aucx) aucwVar.instance;
        aucxVar.b |= 1;
        aucxVar.c = false;
        c = (aucx) aucwVar.build();
        aucw aucwVar2 = (aucw) aucx.a.createBuilder();
        aucwVar2.copyOnWrite();
        aucx aucxVar2 = (aucx) aucwVar2.instance;
        aucxVar2.b |= 1;
        aucxVar2.c = true;
        avoe avoeVar = avoe.NONE;
        aucwVar2.copyOnWrite();
        aucx aucxVar3 = (aucx) aucwVar2.instance;
        aucxVar3.d = avoeVar.a();
        aucxVar3.b |= 2;
        d = (aucx) aucwVar2.build();
        aucw aucwVar3 = (aucw) aucx.a.createBuilder();
        aucwVar3.copyOnWrite();
        aucx aucxVar4 = (aucx) aucwVar3.instance;
        aucxVar4.b |= 1;
        aucxVar4.c = true;
        avoe avoeVar2 = avoe.RCS_GROUP_SELF_ONLY;
        aucwVar3.copyOnWrite();
        aucx aucxVar5 = (aucx) aucwVar3.instance;
        aucxVar5.d = avoeVar2.a();
        aucxVar5.b |= 2;
        e = (aucx) aucwVar3.build();
        aucw aucwVar4 = (aucw) aucx.a.createBuilder();
        aucwVar4.copyOnWrite();
        aucx aucxVar6 = (aucx) aucwVar4.instance;
        aucxVar6.b |= 1;
        aucxVar6.c = true;
        avoe avoeVar3 = avoe.RCS_GROUP_NOT_FOUND;
        aucwVar4.copyOnWrite();
        aucx aucxVar7 = (aucx) aucwVar4.instance;
        aucxVar7.d = avoeVar3.a();
        aucxVar7.b |= 2;
        f = (aucx) aucwVar4.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(String str, atrj atrjVar) {
        ekrw ekrwVarN = b.n();
        ekrwVarN.X(cqnc.r, atrjVar.f().toString());
        ekrwVarN.X(cqnc.N, atrjVar.o());
        ((eksl) ekrwVarN.h("com/google/android/apps/messaging/shared/chatapi/groups/groupevent/GroupEventErrorStateConverter", "logExistingErrorState", 238, "GroupEventErrorStateConverter.java")).D("#%s existing error state %s", str, atrjVar.d().name());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019c  */
    @Override // defpackage.atsk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ auey a(Object obj, atrj atrjVar) {
        aucx aucxVar;
        audc audcVar = (audc) obj;
        ejwl.b(audcVar.e.equals(atrjVar.o()), "GroupEvent conversation ID does not match database RCS group ID");
        aucv aucvVar = audcVar.s;
        if (aucvVar == null) {
            aucvVar = aucv.a;
        }
        eksp ekspVar = b;
        ekrw ekrwVarO = ekspVar.o();
        ekrz ekrzVar = cqnc.r;
        ekrwVarO.X(ekrzVar, atrjVar.f().toString());
        ekrz ekrzVar2 = cqnc.N;
        ekrwVarO.X(ekrzVar2, atrjVar.o());
        eksl ekslVar = (eksl) ekrwVarO.h("com/google/android/apps/messaging/shared/chatapi/groups/groupevent/GroupEventErrorStateConverter", "createGroupErrorStateChange", 87, "GroupEventErrorStateConverter.java");
        aucu aucuVarB = aucu.b(aucvVar.c);
        if (aucuVarB == null) {
            aucuVarB = aucu.CAUSE_UNSPECIFIED;
        }
        ekslVar.t("GroupEventErrorStateConverter with cause %s", aucuVarB);
        aucu aucuVarB2 = aucu.b(aucvVar.c);
        if (aucuVarB2 == null) {
            aucuVarB2 = aucu.CAUSE_UNSPECIFIED;
        }
        int iOrdinal = aucuVarB2.ordinal();
        if (iOrdinal == 0) {
            aucv aucvVar2 = audcVar.s;
            if (aucvVar2 == null) {
                aucvVar2 = aucv.a;
            }
            aucu aucuVarB3 = aucu.b(aucvVar2.c);
            if (aucuVarB3 == null) {
                aucuVarB3 = aucu.CAUSE_UNSPECIFIED;
            }
            aucu aucuVar = aucu.CAUSE_UNSPECIFIED;
            boolean zEquals = aucuVarB3.equals(aucuVar);
            aucu aucuVarB4 = aucu.b(aucvVar2.c);
            if (aucuVarB4 != null) {
                aucuVar = aucuVarB4;
            }
            ejwl.f(zEquals, "#handleCauseUnspecified with wrong cause %s", aucuVar);
            int iOrdinal2 = atrjVar.d().ordinal();
            if (iOrdinal2 == 0) {
                aucxVar = c;
            } else if (iOrdinal2 == 1) {
                evtg evtgVar = audcVar.g;
                final aubq aubqVar = audcVar.t;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                if (Collection.EL.stream(evtgVar).anyMatch(new Predicate() { // from class: atpt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    /* renamed from: negate */
                    public final /* synthetic */ Predicate mo538negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        int i = atpu.a;
                        return !((aubq) obj2).equals(aubqVar);
                    }
                })) {
                    aucxVar = d;
                }
            } else if (iOrdinal2 != 2 && iOrdinal2 != 3 && iOrdinal2 != 4) {
                eksl ekslVar2 = (eksl) ekspVar.j();
                ekslVar2.X(ekrzVar, atrjVar.f().toString());
                ekslVar2.X(ekrzVar2, atrjVar.o());
                ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/chatapi/groups/groupevent/GroupEventErrorStateConverter", "handleCauseUnspecified", 155, "GroupEventErrorStateConverter.java")).r("#handleCauseUnspecified undefined existing error state %s", atrjVar.d().a());
                aucxVar = c;
            }
        } else if (iOrdinal == 1) {
            aucv aucvVar3 = audcVar.s;
            if (aucvVar3 == null) {
                aucvVar3 = aucv.a;
            }
            aucu aucuVarB5 = aucu.b(aucvVar3.c);
            if (aucuVarB5 == null) {
                aucuVarB5 = aucu.CAUSE_UNSPECIFIED;
            }
            boolean zEquals2 = aucuVarB5.equals(aucu.CAUSE_ONLY_SELF_IN_GROUP);
            aucu aucuVarB6 = aucu.b(aucvVar3.c);
            if (aucuVarB6 == null) {
                aucuVarB6 = aucu.CAUSE_UNSPECIFIED;
            }
            ejwl.f(zEquals2, "#handleCauseOnlySelfInGroup with wrong cause %s", aucuVarB6);
            b("handleCauseOnlySelfInGroup", atrjVar);
            aucxVar = avoe.RCS_GROUP_SELF_ONLY.equals(atrjVar.d()) ? c : e;
        } else if (iOrdinal != 2) {
            eksl ekslVar3 = (eksl) ekspVar.j();
            ekslVar3.X(ekrzVar, atrjVar.f().toString());
            ekslVar3.X(ekrzVar2, atrjVar.o());
            eksl ekslVar4 = (eksl) ekslVar3.h("com/google/android/apps/messaging/shared/chatapi/groups/groupevent/GroupEventErrorStateConverter", "createGroupErrorStateChange", 104, "GroupEventErrorStateConverter.java");
            aucu aucuVarB7 = aucu.b(aucvVar.c);
            if (aucuVarB7 == null) {
                aucuVarB7 = aucu.CAUSE_UNSPECIFIED;
            }
            ekslVar4.r("GroupEventErrorStateConverter unrecognized cause %s", aucuVarB7.d);
            aucxVar = c;
        } else {
            aucv aucvVar4 = audcVar.s;
            if (aucvVar4 == null) {
                aucvVar4 = aucv.a;
            }
            aucu aucuVarB8 = aucu.b(aucvVar4.c);
            if (aucuVarB8 == null) {
                aucuVarB8 = aucu.CAUSE_UNSPECIFIED;
            }
            boolean zEquals3 = aucuVarB8.equals(aucu.CAUSE_GROUP_NOT_FOUND);
            aucu aucuVarB9 = aucu.b(aucvVar4.c);
            if (aucuVarB9 == null) {
                aucuVarB9 = aucu.CAUSE_UNSPECIFIED;
            }
            ejwl.f(zEquals3, "#handleCauseGroupNotFound with wrong cause %s", aucuVarB9);
            b("handleCauseGroupNotFound", atrjVar);
            aucxVar = avoe.RCS_GROUP_NOT_FOUND.equals(atrjVar.d()) ? c : f;
        }
        auex auexVar = (auex) auey.a.createBuilder();
        String str = audcVar.e;
        auexVar.copyOnWrite();
        auey aueyVar = (auey) auexVar.instance;
        str.getClass();
        aueyVar.b |= 1;
        aueyVar.c = str;
        auexVar.copyOnWrite();
        auey aueyVar2 = (auey) auexVar.instance;
        aucxVar.getClass();
        aueyVar2.j = aucxVar;
        aueyVar2.b |= 128;
        return (auey) auexVar.build();
    }
}
