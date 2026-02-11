package defpackage;

import java.util.Map;
import java.util.Map.Entry;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class hvm<E extends Map.Entry<? extends K, ? extends V>, K, V> extends fcun<E> {
    public abstract boolean a(Map.Entry entry);

    public abstract boolean b(Map.Entry entry);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if ((true != (entry instanceof Object) ? null : entry) instanceof Map.Entry) {
            return a(entry);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if ((true != (entry instanceof Object) ? null : entry) instanceof Map.Entry) {
            return b(entry);
        }
        return false;
    }
}
