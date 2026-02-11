package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtwk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(dtma dtmaVar, dtma dtmaVar2) {
        return b(dtmaVar, dtmaVar2, new ejwm() { // from class: dtwa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return (((dtma) obj).b & 2) != 0;
            }
        }, new ejvr() { // from class: dtwb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dtma) obj).d;
            }
        }) && b(dtmaVar, dtmaVar2, new ejwm() { // from class: dtwc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return (((dtma) obj).b & 1) != 0;
            }
        }, new ejvr() { // from class: dtwd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dtma) obj).c;
            }
        }) && b(dtmaVar, dtmaVar2, new ejwm() { // from class: dtwe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return (((dtma) obj).b & 4) != 0;
            }
        }, new ejvr() { // from class: dtwf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dtma) obj).e;
            }
        }) && b(dtmaVar, dtmaVar2, new ejwm() { // from class: dtwg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return (((dtma) obj).b & 8) != 0;
            }
        }, new ejvr() { // from class: dtwh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Integer.valueOf(((dtma) obj).f);
            }
        }) && b(dtmaVar, dtmaVar2, new ejwm() { // from class: dtwi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return (((dtma) obj).b & 16) != 0;
            }
        }, new ejvr() { // from class: dtwj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                dtlz dtlzVarB = dtlz.b(((dtma) obj).g);
                return dtlzVarB == null ? dtlz.UNSPECIFIED : dtlzVarB;
            }
        }) && dtmaVar.h.size() == dtmaVar2.h.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean b(dtma dtmaVar, dtma dtmaVar2, ejwm ejwmVar, ejvr ejvrVar) {
        return !ejwmVar.a(dtmaVar) ? !ejwmVar.a(dtmaVar2) : ejvrVar.apply(dtmaVar).equals(ejvrVar.apply(dtmaVar2));
    }
}
