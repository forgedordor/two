package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afpe implements afoo {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/attachments/DraftAttachmentUiAdapterImpl");
    public static final djcq b = new djcq(fcvo.a, new fdap() { // from class: afoq
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Integer) obj).intValue();
            return fctx.a;
        }
    }, new fdap() { // from class: afor
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Integer) obj).intValue();
            return fctx.a;
        }
    }, new fdap() { // from class: afos
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Integer) obj).intValue();
            return fctx.a;
        }
    });
    public final fdjx c;
    public final wre d;
    public final wkk e;
    public final Map f;
    private final fdvc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afpe(fdjx fdjxVar, wre wreVar, wkk wkkVar, wjc wjcVar) {
        fdjxVar.getClass();
        wreVar.getClass();
        wjcVar.getClass();
        this.c = fdjxVar;
        this.d = wreVar;
        this.e = wkkVar;
        this.f = new LinkedHashMap();
        afoy afoyVar = new afoy(wjcVar.f, this);
        afov afovVar = new afov(null, this);
        int i = fdsn.a;
        this.g = fdtg.b(new fdwg(afovVar, afoyVar), fdjxVar, fdur.b, b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afoo
    public final fdvc a() {
        return this.g;
    }
}
