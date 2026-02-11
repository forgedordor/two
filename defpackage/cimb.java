package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cimb {
    public static final cimb a = cilx.a(new fdap() { // from class: cilv
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            cimb cimbVar = cimb.a;
            ((cime) obj).getClass();
            return fctx.a;
        }
    });
    public final cimd b;
    public final int c;
    public final int d;
    public final int e;
    public final cily f;
    public final cilz g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cimb(cimd cimdVar, int i) {
        Integer num;
        this.b = cimdVar;
        this.c = i;
        Iterator it = cimdVar.b.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((cilt) it.next()).b.length());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((cilt) it.next()).b.length());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        this.d = iIntValue;
        this.e = iIntValue + 1;
        this.f = new cily(this);
        this.g = new cilz(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(String str, cima cimaVar) {
        cimd cimdVarB = cimaVar.b();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cimdVarB != null) {
                cimdVarB = (cimd) cimdVarB.a.get(Character.valueOf(cimc.a(cCharAt)));
                if (cimdVarB == null) {
                    cimdVarB = cCharAt == '@' ? cimaVar.a() : null;
                }
            }
        }
        return cimaVar.c(cimdVarB);
    }
}
