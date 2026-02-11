package defpackage;

import j$.time.Duration;
import j$.util.Optional;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctam {
    public static final cczv a = cdag.h(cdag.b, "enable_wear_clearcut_rpc_logging", true);
    public static final enly b = enly.SUCCESS;
    public static final enly c = enly.GMS_ERROR;
    private final fcsu d;
    private final Optional e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctam(fcsu fcsuVar, Optional optional) {
        fcsuVar.getClass();
        this.d = fcsuVar;
        this.e = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final enly a(Throwable th) {
        return th instanceof dcff ? ctah.a(((dcff) th).a()) : th instanceof TimeoutException ? enly.TASK_TIMEOUT : enly.CLIENT_FAILURE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        Object objE = a.e();
        objE.getClass();
        return ((Boolean) objE).booleanValue();
    }

    /* JADX DEBUG: Class process forced to load method for inline: elgn.a(elim):elin */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, String str, String str2, Duration duration, enly enlyVar) {
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellgVar.getClass();
        elim elimVar = (elim) elin.a.createBuilder();
        elimVar.getClass();
        elvg elvgVar = cqbe.a;
        elvgVar.getClass();
        elgn.b(elvgVar, elimVar);
        elgr.c(elgn.a(elimVar), ellgVar);
        elgr.g(ellf.BUGLE_WEAR_GMS_RPC_RELIABILITY, ellgVar);
        enlt enltVar = (enlt) enlz.a.createBuilder();
        enltVar.getClass();
        this.e.isPresent();
        enltVar.copyOnWrite();
        enlz enlzVar = (enlz) enltVar.instance;
        int i2 = 2;
        enlzVar.c = 2;
        enlzVar.b |= 1;
        enltVar.copyOnWrite();
        enlz enlzVar2 = (enlz) enltVar.instance;
        enlzVar2.d = i - 1;
        enlzVar2.b |= 2;
        switch (str.hashCode()) {
            case -2092872671:
                if (!str.equals("/bugle/rpc/proto/v1/list_conversations/LOAD_TYPE_LATEST")) {
                    i2 = 1;
                    break;
                } else {
                    i2 = 23;
                    break;
                }
            case -1880220590:
                if (str.equals("/bugle/rpc/open_conversation/")) {
                    i2 = 5;
                    break;
                }
                break;
            case -1399332381:
                if (str.equals("/bugle/rpc/mark_as_read/")) {
                    i2 = 4;
                    break;
                }
                break;
            case -1036012271:
                if (str.equals("/bugle/rpc/proto/v1/list_conversations/LOAD_TYPE_PREVIOUS")) {
                    i2 = 20;
                    break;
                }
                break;
            case -760192552:
                if (str.equals("/bugle/watch_version/")) {
                    i2 = 16;
                    break;
                }
                break;
            case -594336012:
                if (str.equals("/bugle/rpc/more_messages/")) {
                    i2 = 11;
                    break;
                }
                break;
            case -470962684:
                if (str.equals("/bugle/rpc/download_message/")) {
                    i2 = 9;
                    break;
                }
                break;
            case -432179413:
                if (str.equals("/bugle/phone_config/")) {
                    i2 = 15;
                    break;
                }
                break;
            case -398236043:
                if (str.equals("/bugle/rpc/call_contact/")) {
                    i2 = 13;
                    break;
                }
                break;
            case -197273462:
                if (str.equals("/bugle/rpc/update_data/")) {
                    i2 = 3;
                    break;
                }
                break;
            case 128641265:
                if (str.equals("/bugle/rpc/resend_message/")) {
                    i2 = 6;
                    break;
                }
                break;
            case 163286401:
                if (str.equals("/bugle/rpc/delete_message/")) {
                    i2 = 7;
                    break;
                }
                break;
            case 320335056:
                if (str.equals("/bugle/rpc/proto/v1/conversations_list/")) {
                    i2 = 27;
                    break;
                }
                break;
            case 454588624:
                if (str.equals("/bugle/attachments/")) {
                    i2 = 26;
                    break;
                }
                break;
            case 471377826:
                if (str.equals("/bugle/rpc/ping/")) {
                    i2 = 24;
                    break;
                }
                break;
            case 711558340:
                if (str.equals("/bugle/rpc/create_conversation/")) {
                    i2 = 12;
                    break;
                }
                break;
            case 858870768:
                if (str.equals("/bugle/conversations/")) {
                    i2 = 14;
                    break;
                }
                break;
            case 1019109051:
                if (str.equals("/bugle/rpc/proto/v1/request_more_messages/")) {
                    i2 = 28;
                    break;
                }
                break;
            case 1124666163:
                if (str.equals("/bugle/rpc/delete_conversation/")) {
                    i2 = 8;
                    break;
                }
                break;
            case 1261709220:
                if (str.equals("/bugle/rpc/request_more_messages/")) {
                    i2 = 10;
                    break;
                }
                break;
            case 1902740071:
                if (str.equals("/bugle/rpc/proto/v1/list_conversations/LOAD_TYPE_AROUND")) {
                    i2 = 22;
                    break;
                }
                break;
            case 1915202061:
                if (str.equals("/bugle/rpc/proto/v1/list_conversations/LOAD_TYPE_NEXT")) {
                    i2 = 21;
                    break;
                }
                break;
            case 2006227991:
                if (str.equals("/bugle/rpc/conversation_deleted/")) {
                    i2 = 25;
                    break;
                }
                break;
            case 2097144196:
                if (!str.equals("/bugle/rpc/send_message/")) {
                }
                break;
        }
        enltVar.copyOnWrite();
        enlz enlzVar3 = (enlz) enltVar.instance;
        enlzVar3.e = i2 - 1;
        enlzVar3.b |= 4;
        if (str2.length() > 0) {
            enltVar.copyOnWrite();
            enlz enlzVar4 = (enlz) enltVar.instance;
            enlzVar4.b |= 16;
            enlzVar4.g = str2;
        }
        if (enlyVar != null) {
            enltVar.copyOnWrite();
            enlz enlzVar5 = (enlz) enltVar.instance;
            enlzVar5.f = enlyVar.M;
            enlzVar5.b |= 8;
        }
        if (duration != null) {
            long millis = duration.toMillis();
            enltVar.copyOnWrite();
            enlz enlzVar6 = (enlz) enltVar.instance;
            enlzVar6.b |= 32;
            enlzVar6.h = millis;
        }
        evsn evsnVarBuild = enltVar.build();
        evsnVarBuild.getClass();
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.aP = (enlz) evsnVarBuild;
        ellhVar.e |= 524288;
        ((aill) this.d.b()).j((ellg) elgr.a(ellgVar).toBuilder());
    }
}
