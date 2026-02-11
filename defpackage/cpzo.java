package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpzo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/cloudstore/shared/overlapmanager/CmsFeatureOverlapManager");
    private final aurx b;
    private final Map c;
    private final dqsn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpzo(aurx aurxVar, Map map, dqsn dqsnVar) {
        this.b = aurxVar;
        this.c = map;
        this.d = dqsnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa A[PHI: r16
      0x00aa: PHI (r16v2 char) = (r16v0 char), (r16v3 char), (r16v4 char), (r16v4 char) binds: [B:41:0x00a8, B:37:0x009c, B:32:0x0090, B:19:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i) {
        char c;
        ejwl.a(this.d.i());
        try {
            aurx aurxVar = this.b;
            auml aumlVarB = aurxVar.b();
            auml aumlVarA = aurxVar.a();
            cpzq cpzqVar = (cpzq) cpzr.a.get(new cpzs(aumlVarB, aumlVarA));
            if (cpzqVar == null) {
                throw new cpzm(aumlVarB, aumlVarA);
            }
            ekrg ekrgVar = a;
            ekrw ekrwVarE = ekrgVar.e();
            ekrz ekrzVar = eksq.a;
            ekrwVarE.X(ekrzVar, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/util/cloudstore/shared/overlapmanager/CmsFeatureOverlapManager", "getCurrentUserStateFromSettings", 178, "CmsFeatureOverlapManager.java")).t("Current state is = %s", cpzqVar.name());
            int i2 = i - 1;
            int i3 = 5;
            if (i2 == 1) {
                c = 0;
                int iOrdinal = cpzqVar.ordinal();
                if (iOrdinal == 1) {
                    i3 = 0;
                } else if (iOrdinal != 2) {
                }
            } else if (i2 != 2) {
                c = 0;
                if (i2 != 3) {
                    int iOrdinal2 = cpzqVar.ordinal();
                    i3 = (iOrdinal2 == 2 || iOrdinal2 == 3 || iOrdinal2 == 5 || iOrdinal2 == 6 || iOrdinal2 == 8 || iOrdinal2 == 9) ? (aumlVarB.equals(auml.DISABLED) || aumlVarB.equals(auml.UNSPECIFIED_STATUS)) ? 3 : 4 : -1;
                } else {
                    int iOrdinal3 = cpzqVar.ordinal();
                    if (iOrdinal3 == 3) {
                        i3 = 2;
                    } else {
                        if (iOrdinal3 != 12) {
                            switch (iOrdinal3) {
                            }
                        }
                        i3 = 6;
                    }
                }
            } else {
                c = 0;
                if (cpzqVar == cpzq.NO_FEATURE_IS_ON) {
                    i3 = 1;
                }
            }
            if (i3 == -1) {
                throw new cpzn(cpzqVar, i);
            }
            if (i3 == 6) {
                return 6;
            }
            Map map = this.c;
            Integer numValueOf = Integer.valueOf(i3);
            cpzp cpzpVar = (cpzp) map.get(numValueOf);
            if (cpzpVar == null) {
                Object[] objArr = new Object[1];
                objArr[c] = numValueOf;
                throw new UnsupportedOperationException(String.format("Cannot find binding for ConfigStateCommand command: %s", objArr));
            }
            ekrw ekrwVarE2 = ekrgVar.e();
            ekrwVarE2.X(ekrzVar, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/util/cloudstore/shared/overlapmanager/CmsFeatureOverlapManager", "configureUserStatesForAction", 144, "CmsFeatureOverlapManager.java")).r("execute command: %s", i3);
            cpzpVar.a();
            return i3;
        } catch (evtj e) {
            throw new IllegalArgumentException(e);
        }
    }
}
