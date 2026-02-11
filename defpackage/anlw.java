package defpackage;

import android.content.res.Resources;
import android.os.Build;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anlw implements anly {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/status/OutgoingFailedStatusHandler");
    private final aqbh b;
    private final bahv c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anlw(aqbh aqbhVar, bahv bahvVar, fcsu fcsuVar) {
        aqbhVar.getClass();
        bahvVar.getClass();
        fcsuVar.getClass();
        this.b = aqbhVar;
        this.c = bahvVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anmk
    public final /* synthetic */ anlb a(Resources resources, MessagesTable.BindData bindData, ekgb ekgbVar, andw andwVar, ancl anclVar, ajts ajtsVar) {
        return anlx.a(this, resources, bindData, ekgbVar, andwVar, anclVar, ajtsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anmk
    public final /* synthetic */ anpj b(Resources resources, MessagesTable.BindData bindData, ekgb ekgbVar, andw andwVar, ancl anclVar, ajts ajtsVar) {
        return anmj.a(this, resources, bindData, ekgbVar, andwVar, anclVar, ajtsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178  */
    @Override // defpackage.anly
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final anla c(Resources resources, MessagesTable.BindData bindData, ekgb ekgbVar, andw andwVar, ancl anclVar, ajts ajtsVar) throws Resources.NotFoundException {
        String string;
        String str;
        ResolvedRecipient resolvedRecipient;
        alqm alqmVarG;
        boolean z;
        boolean z2;
        int iM = bindData.m();
        int i = R.string.message_status_not_sent;
        if (iM == 0) {
            int iQ = bindData.q();
            String strAb = bindData.ab();
            if (strAb == null || strAb.length() == 0 || iQ == -1) {
                string = resources.getString(R.string.message_status_not_sent);
            } else {
                String strA = cmtx.a(strAb).a(iQ, resources);
                if (!fdbq.f(strA, resources.getString(R.string.message_status_send_failed))) {
                    str = strA;
                    ((ekrd) a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/status/OutgoingFailedStatusHandler", "convertFailure", 67, "OutgoingFailedStatusHandler.kt")).D("Message with id %s has status %s", bindData.E().b(), str);
                    if (bindData.m() == 3) {
                    }
                    if (Build.VERSION.SDK_INT >= 27) {
                    }
                    if (this.b.a()) {
                    }
                    if (((aquo) this.d.b()).a()) {
                        z2 = false;
                    }
                    return new anla(str, 2, true, z, true, false, z, z2, z, 32);
                }
                string = resources.getString(R.string.message_status_not_sent);
            }
        } else {
            if (iM != 3) {
                int iN = bindData.n();
                if (iN == 135) {
                    i = R.string.mms_failure_outgoing_content;
                    string = resources.getString(i);
                } else if (iN == 136) {
                    i = R.string.mms_failure_outgoing_unsupported;
                    string = resources.getString(i);
                } else if (iN == 193) {
                    i = R.string.mms_failure_outgoing_address;
                    string = resources.getString(i);
                } else {
                    if (iN != 229) {
                        switch (iN) {
                            case 130:
                                i = R.string.mms_failure_outgoing_service;
                                break;
                            case 131:
                                i = R.string.mms_failure_outgoing_corrupt;
                                break;
                            case 132:
                                break;
                            default:
                                switch (iN) {
                                    case 225:
                                        break;
                                    case 226:
                                        break;
                                    case 227:
                                        break;
                                    default:
                                        switch (iN) {
                                            case 10000:
                                                i = R.string.mms_failure_outgoing_too_large;
                                                break;
                                            case 10001:
                                                i = R.string.mms_failure_attachment_failed;
                                                break;
                                            case 10002:
                                                i = R.string.mms_failure_lost_rcs_v2;
                                                break;
                                        }
                                }
                        }
                    }
                    string = resources.getString(i);
                }
                ((ekrd) a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/status/OutgoingFailedStatusHandler", "convertFailure", 67, "OutgoingFailedStatusHandler.kt")).D("Message with id %s has status %s", bindData.E().b(), str);
                boolean z3 = bindData.m() == 3 && !ajtsVar.S();
                boolean z4 = Build.VERSION.SDK_INT >= 27 && bindData.p() == 8 && bindData.m() == 0;
                if (this.b.a()) {
                    ekgb ekgbVarD = andwVar.d();
                    ekgbVarD.getClass();
                    if (ekgbVarD.isEmpty()) {
                        ekgb ekgbVarD2 = andwVar.d();
                        ekgbVarD2.getClass();
                        resolvedRecipient = (ResolvedRecipient) fcva.Y(ekgbVarD2);
                        if (resolvedRecipient != null && (alqmVarG = resolvedRecipient.g()) != null) {
                            alqmVarG.z();
                        }
                    } else {
                        Iterator<E> it = ekgbVarD.iterator();
                        while (it.hasNext()) {
                            if (((ResolvedRecipient) it.next()).g().B()) {
                                Stream stream = Collection.EL.stream(ekgbVar);
                                final anlu anluVar = new anlu(this.c);
                                Stream map = stream.map(new Function() { // from class: anls
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return anluVar.invoke(obj);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                final anlv anlvVar = anlv.a;
                                z = map.anyMatch(new Predicate() { // from class: anlt
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    /* renamed from: negate */
                                    public final /* synthetic */ Predicate mo538negate() {
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return ((Boolean) anlvVar.invoke(obj)).booleanValue();
                                    }
                                }) || ajtsVar.B() != 9;
                            }
                        }
                        ekgb ekgbVarD22 = andwVar.d();
                        ekgbVarD22.getClass();
                        resolvedRecipient = (ResolvedRecipient) fcva.Y(ekgbVarD22);
                        if (resolvedRecipient != null) {
                            alqmVarG.z();
                        }
                    }
                }
                if (((aquo) this.d.b()).a() && andwVar.d().size() == 1) {
                    ekgb ekgbVarD3 = andwVar.d();
                    ekgbVarD3.getClass();
                    if (((ResolvedRecipient) fcva.N(ekgbVarD3)).g().v()) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
                return new anla(str, 2, true, z3, true, false, z, z2, z4, 32);
            }
            string = resources.getString(R.string.message_status_not_sent);
        }
        str = string;
        ((ekrd) a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/status/OutgoingFailedStatusHandler", "convertFailure", 67, "OutgoingFailedStatusHandler.kt")).D("Message with id %s has status %s", bindData.E().b(), str);
        if (bindData.m() == 3) {
        }
        if (Build.VERSION.SDK_INT >= 27) {
        }
        if (this.b.a()) {
        }
        if (((aquo) this.d.b()).a()) {
        }
        return new anla(str, 2, true, z3, true, false, z, z2, z4, 32);
    }
}
