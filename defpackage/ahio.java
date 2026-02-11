package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahio implements csph {
    final /* synthetic */ ahjq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahio(ahjq ahjqVar) {
        this.a = ahjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csph
    public final cspf a(ConversationIdType conversationIdType) {
        ahjq ahjqVar = this.a;
        ahnh ahnhVar = ahjqVar.a.a;
        eyik eyikVar = ahnhVar.Gz;
        ahjr ahjrVar = ahjqVar.b;
        eyik eyikVar2 = ahjrVar.F;
        eyik eyikVar3 = ahjrVar.ar;
        fdjx fdjxVar = (fdjx) ahnhVar.oS.b();
        return new cspf(ahjrVar.cA, ahjrVar.cs, ahjrVar.cu, eyikVar, eyikVar2, eyikVar3, ahjrVar.cB, fdjxVar, conversationIdType);
    }
}
