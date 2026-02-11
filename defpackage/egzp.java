package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class egzp extends egyk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static egzp b(ekhx ekhxVar) {
        ejwl.b(ekhxVar.size() > 1, "A set key must have at least two members.");
        return new egya(ekhxVar);
    }

    @Override // defpackage.egyk
    public abstract ekhx a();
}
