package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayey implements eora {
    final /* synthetic */ MessageIdType a;
    final /* synthetic */ ayez b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayey(ayez ayezVar, MessageIdType messageIdType) {
        this.a = messageIdType;
        this.b = ayezVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.b.d((crbg) obj, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        cqbd cqbdVarE = ayez.a.e();
        cqbdVarE.I("Error in p2p suggestions request");
        cqbdVarE.I(this.a);
        cqbdVarE.s(th);
    }
}
