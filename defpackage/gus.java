package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gus implements ixm {
    final /* synthetic */ String a = GroupManagementRequest.ACTION_TAG;
    final /* synthetic */ String b = "dismissAction";
    final /* synthetic */ String c = ConversationSuggestion.SUGGESTION_PROPERTY_TEXT;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int a(ivu ivuVar, List list, int i) {
        return ixl.a(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int b(ivu ivuVar, List list, int i) {
        return ixl.b(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int c(ivu ivuVar, List list, int i) {
        return ixl.c(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixm
    public final /* synthetic */ int d(ivu ivuVar, List list, int i) {
        return ixl.d(this, ivuVar, list, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013f  */
    @Override // defpackage.ixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn e(ixp ixpVar, List list, long j) {
        Object obj;
        Object obj2;
        int i;
        int iEp;
        int iEp2;
        int iMax;
        final int i2;
        final int i3;
        int i4;
        int iEi;
        int iMin = Math.min(kil.b(j), ixpVar.ep(600.0f));
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            String str = this.a;
            obj = list.get(i5);
            if (fdbq.f(iwa.b((ixk) obj), str)) {
                break;
            }
            i5++;
        }
        ixk ixkVar = (ixk) obj;
        iyl iylVarE = ixkVar != null ? ixkVar.e(j) : null;
        String str2 = this.b;
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (fdbq.f(iwa.b((ixk) obj2), str2)) {
                break;
            }
            i6++;
        }
        ixk ixkVar2 = (ixk) obj2;
        final iyl iylVarE2 = ixkVar2 != null ? ixkVar2.e(j) : null;
        int i7 = iylVarE != null ? iylVarE.a : 0;
        int i8 = iylVarE != null ? iylVarE.b : 0;
        int i9 = iylVarE2 != null ? iylVarE2.a : 0;
        int i10 = iylVarE2 != null ? iylVarE2.b : 0;
        if (i9 == 0) {
            iEp = ixpVar.ep(8.0f);
            i = 0;
        } else {
            i = i9;
            iEp = 0;
        }
        int i11 = iMin - i7;
        int iD = kil.d(j);
        String str3 = this.c;
        int size3 = list.size();
        for (int i12 = 0; i12 < size3; i12++) {
            ixk ixkVar3 = (ixk) list.get(i12);
            if (fdbq.f(iwa.b(ixkVar3), str3)) {
                final iyl iylVarE3 = ixkVar3.e(kil.m(j, 0, fddu.f((i11 - i) - iEp, iD), 0, 0, 9));
                ivg ivgVar = iuc.a;
                int iEi2 = iylVarE3.ei(ivgVar);
                int iEi3 = iylVarE3.ei(iuc.b);
                boolean z = true;
                boolean z2 = (iEi2 == Integer.MIN_VALUE || iEi3 == Integer.MIN_VALUE) ? false : true;
                if (iEi2 != iEi3 && z2) {
                    z = false;
                }
                final int i13 = iMin - i;
                final int i14 = i13 - i7;
                if (z) {
                    iMax = Math.max(ixpVar.ep(48.0f), Math.max(i8, i10));
                    iEp2 = (iMax - iylVarE3.b) / 2;
                    i4 = (iylVarE == null || (iEi = iylVarE.ei(ivgVar)) == Integer.MIN_VALUE) ? 0 : (iEi2 + iEp2) - iEi;
                } else {
                    iEp2 = ixpVar.ep(30.0f) - iEi2;
                    iMax = Math.max(ixpVar.ep(68.0f), iylVarE3.b + iEp2);
                    if (iylVarE == null) {
                        i2 = iEp2;
                        i3 = 0;
                        final int i15 = iylVarE2 == null ? (iMax - iylVarE2.b) / 2 : 0;
                        final iyl iylVar = iylVarE;
                        return ixpVar.ej(iMin, iMax, fcvp.a, new fdap() { // from class: gur
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                iyk iykVar = (iyk) obj3;
                                iyk.A(iykVar, iylVarE3, 0, i2);
                                iyl iylVar2 = iylVarE2;
                                if (iylVar2 != null) {
                                    iyk.A(iykVar, iylVar2, i13, i15);
                                }
                                iyl iylVar3 = iylVar;
                                if (iylVar3 != null) {
                                    iyk.A(iykVar, iylVar3, i14, i3);
                                }
                                return fctx.a;
                            }
                        });
                    }
                    i4 = (iMax - iylVarE.b) / 2;
                }
                i3 = i4;
                i2 = iEp2;
                if (iylVarE2 == null) {
                }
                final iyl iylVar2 = iylVarE;
                return ixpVar.ej(iMin, iMax, fcvp.a, new fdap() { // from class: gur
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        iyk iykVar = (iyk) obj3;
                        iyk.A(iykVar, iylVarE3, 0, i2);
                        iyl iylVar22 = iylVarE2;
                        if (iylVar22 != null) {
                            iyk.A(iykVar, iylVar22, i13, i15);
                        }
                        iyl iylVar3 = iylVar2;
                        if (iylVar3 != null) {
                            iyk.A(iykVar, iylVar3, i14, i3);
                        }
                        return fctx.a;
                    }
                });
            }
        }
        kjw.a("Collection contains no element matching the predicate.");
        throw new fcta();
    }
}
