package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djcq {
    public final List a;
    public final fdap b;
    public final fdap c;
    public final fdap d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djcq(List list, fdap fdapVar, fdap fdapVar2, fdap fdapVar3) {
        this.a = list;
        this.b = fdapVar;
        this.c = fdapVar2;
        this.d = fdapVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djcq)) {
            return false;
        }
        djcq djcqVar = (djcq) obj;
        return fdbq.f(this.a, djcqVar.a) && fdbq.f(this.b, djcqVar.b) && fdbq.f(this.c, djcqVar.c) && fdbq.f(this.d, djcqVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ComposeRowDraftAttachmentUiData(attachments=" + this.a + ", onClick=" + this.b + ", onRemove=" + this.c + ", onMagicEdit=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r2v0 java.util.List)
      (r3v0 fdap)
      (r4v0 fdap)
      (wrap:fdap:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: djcp.<init>():void type: CONSTRUCTOR)
     A[MD:(java.util.List, fdap, fdap, fdap):void (m)] (LINE:2) call: djcq.<init>(java.util.List, fdap, fdap, fdap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ djcq(List list, fdap fdapVar, fdap fdapVar2) {
        this(list, fdapVar, fdapVar2, new fdap() { // from class: djcp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((Integer) obj).intValue();
                return fctx.a;
            }
        });
    }
}
