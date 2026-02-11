package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zvx {
    public final fdpl a;
    public final ConversationId b;
    public final fdpl c;
    public final arqu d;
    public final zvc e;
    public final zvt f;
    public final fcsu g;
    private final ckmn h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zvx(fdpl fdplVar, ConversationId conversationId, fdpl fdplVar2, arqu arquVar, zvc zvcVar, zvt zvtVar, fcsu fcsuVar, ckmn ckmnVar) {
        conversationId.getClass();
        fdplVar2.getClass();
        zvcVar.getClass();
        fcsuVar.getClass();
        ckmnVar.getClass();
        this.a = fdplVar;
        this.b = conversationId;
        this.c = fdplVar2;
        this.d = arquVar;
        this.e = zvcVar;
        this.f = zvtVar;
        this.g = fcsuVar;
        this.h = ckmnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dkzf a(final ajlt ajltVar, final anho anhoVar, angp angpVar) {
        Integer num;
        ekgb ekgbVarA = (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && yji.b(ajltVar)) ? zuq.b : zuq.a;
        if (angpVar != null) {
            List listAq = fcva.aq(ekgbVarA);
            listAq.set(5, angpVar);
            ekgbVarA = ekfv.a(listAq);
        }
        ekgb ekgbVar = ekgbVarA;
        if (anhoVar != null) {
            Integer numValueOf = Integer.valueOf(ekgbVar.indexOf(anhoVar.a));
            num = numValueOf.intValue() == -1 ? null : numValueOf;
        }
        final int i = true != crbf.e() ? 3 : 5;
        return new dkze(this.f.a(ekgbVar, this.h, ajltVar, anhoVar, num, new fdae() { // from class: zvs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }), num, new fdae() { // from class: zvu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                this.a.f.d(ajltVar, anhoVar, i, new fdae() { // from class: zvr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return fctx.a;
                    }
                });
                return fctx.a;
            }
        });
    }
}
