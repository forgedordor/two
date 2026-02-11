package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahlm implements csph {
    final /* synthetic */ ahmz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahlm(ahmz ahmzVar) {
        this.a = ahmzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csph
    public final cspf a(ConversationIdType conversationIdType) {
        ahnh ahnhVar = this.a.a.a;
        return new cspf(ahnhVar.GS, ahnhVar.GF, ahnhVar.GH, ahnhVar.Gz, ahnhVar.sL, ahnhVar.uJ, ahnhVar.GT, (fdjx) ahnhVar.oS.b(), conversationIdType);
    }
}
