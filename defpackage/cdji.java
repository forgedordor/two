package defpackage;

import android.util.SparseBooleanArray;
import j$.util.Optional;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdji {
    public final SparseBooleanArray a = new SparseBooleanArray();
    public final Set b = new LinkedHashSet();
    public final AtomicReference c = new AtomicReference(Optional.empty());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(efwo efwoVar) {
        return this.a.get(efwoVar.a());
    }
}
