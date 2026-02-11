package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
abstract class eknl extends ekpe {
    public abstract ekni a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        a().clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof eknh) {
            eknh eknhVar = (eknh) obj;
            if (eknhVar.a() > 0 && a().b(eknhVar.b()) == eknhVar.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof eknh)) {
            return false;
        }
        eknh eknhVar = (eknh) obj;
        Object objB = eknhVar.b();
        int iA = eknhVar.a();
        if (iA != 0) {
            return a().h(objB, iA);
        }
        return false;
    }
}
