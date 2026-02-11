package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.HashMap;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aard {
    private static final cqce c = cqce.g("Bugle", "DonationCollectorHelper");
    private final fcsu d;
    private final cmvy e;
    public final aarz b = new aarz((String) aasb.a.e());
    public final aary a = new aary();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aard(fcsu fcsuVar, cmvy cmvyVar) {
        this.d = fcsuVar;
        this.e = cmvyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aarg a(aarb aarbVar, MessageCoreData messageCoreData, HashMap map) {
        ParticipantsTable.BindData bindDataB;
        ParticipantsTable.BindData bindData;
        String str;
        String str2;
        Spanned spanned;
        if ((messageCoreData.cI() || !messageCoreData.cK()) && !messageCoreData.cF() && le.w(messageCoreData.am())) {
            String strAB = messageCoreData.aB();
            if (strAB != null) {
                if (map.containsKey(strAB)) {
                    bindData = (ParticipantsTable.BindData) map.get(strAB);
                } else {
                    try {
                        bindDataB = ((bbca) this.d.b()).b(strAB);
                    } catch (Exception e) {
                        cqbd cqbdVarE = c.e();
                        cqbdVarE.I("#getParticipant: Failed to get participant");
                        cqbdVarE.f(strAB);
                        cqbdVarE.s(e);
                    }
                    if (bindDataB == null) {
                        bindData = null;
                    } else {
                        map.put(strAB, bindDataB);
                        bindData = bindDataB;
                    }
                }
                if (bindData != null && !TextUtils.isEmpty(bindData.T())) {
                    boolean zCI = messageCoreData.cI();
                    long jO = zCI ? messageCoreData.o() : messageCoreData.r();
                    if (jO > 0 && ((zCI || ((aaqv) aarbVar).b) && TextUtils.isEmpty(bindData.S()))) {
                        String strT = bindData.T();
                        strT.getClass();
                        aaqv aaqvVar = (aaqv) aarbVar;
                        if (aaqvVar.a || this.e.i(strT) || bbbe.d(bindData)) {
                            String strAs = messageCoreData.as();
                            if (!TextUtils.isEmpty(strAs)) {
                                String strO = bindData.O();
                                if (true == TextUtils.isEmpty(strO)) {
                                    strO = strT;
                                }
                                final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strAs);
                                Collection.EL.stream(aaqvVar.d).forEach(new Consumer() { // from class: aarc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj) {
                                        ((aaso) obj).a(spannableStringBuilder);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                aaqy aaqyVar = new aaqy();
                                aaqyVar.a(true);
                                aaqyVar.a = strT;
                                if (strO == null) {
                                    throw new NullPointerException("Null displayDestination");
                                }
                                aaqyVar.b = strO;
                                aaqyVar.c = spannableStringBuilder;
                                aaqyVar.d = jO;
                                aaqyVar.f = (byte) (aaqyVar.f | 1);
                                aaqyVar.a(zCI);
                                if (aaqyVar.f == 3 && (str = aaqyVar.a) != null && (str2 = aaqyVar.b) != null && (spanned = aaqyVar.c) != null) {
                                    aaqz aaqzVar = new aaqz(str, str2, spanned, aaqyVar.d, aaqyVar.e);
                                    ejwl.a(!TextUtils.isEmpty(aaqzVar.a));
                                    ejwl.a(!TextUtils.isEmpty(aaqzVar.b));
                                    ejwl.a(!TextUtils.isEmpty(aaqzVar.c));
                                    ejwl.a(true);
                                    return aaqzVar;
                                }
                                StringBuilder sb = new StringBuilder();
                                if (aaqyVar.a == null) {
                                    sb.append(" normalizedDestination");
                                }
                                if (aaqyVar.b == null) {
                                    sb.append(" displayDestination");
                                }
                                if (aaqyVar.c == null) {
                                    sb.append(" textContent");
                                }
                                if ((aaqyVar.f & 1) == 0) {
                                    sb.append(" timestamp");
                                }
                                if ((aaqyVar.f & 2) == 0) {
                                    sb.append(" isIncoming");
                                }
                                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
