package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ephz {
    public final ekhx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ephz(ekhx ekhxVar) {
        ekhv ekhvVarI = ekhx.i(ekhxVar.size());
        ekqg ekqgVarListIterator = ekhxVar.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            ekhvVarI.c(ejuf.d((String) ekqgVarListIterator.next()));
        }
        this.a = ekhvVarI.g();
    }
}
