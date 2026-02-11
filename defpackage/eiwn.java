package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiwn extends eixh {
    private final Optional b = Optional.empty();
    private final Optional c = Optional.empty();
    private List d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eixh
    public final eixi b() {
        List list = this.d;
        if (list != null) {
            return new eiwo(this.b, this.c, list);
        }
        throw new IllegalStateException("Missing required properties: listItems");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eixh
    public final void c(List list) {
        if (list == null) {
            throw new NullPointerException("Null listItems");
        }
        this.d = list;
    }
}
