package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.ims.util.common.RcsIntents;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfhn {
    public static final /* synthetic */ int a = 0;
    private static final dfny b = dfod.a(166335292);
    private final dfdd c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfhn(dfdd dfddVar) {
        this.c = dfddVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle a(dfhm dfhmVar) {
        long j;
        Long l;
        dfhf dfhfVar = (dfhf) dfhmVar;
        String str = (String) dfhfVar.k.orElse(null);
        Long l2 = (Long) dfhfVar.i.orElse(-1L);
        long jLongValue = l2.longValue();
        final Bundle bundle = new Bundle();
        bundle.putLong("rcs.intent.extra.sessionid", jLongValue);
        bundle.putString(RcsIntents.EXTRA_FILENAME, str);
        long j2 = dfhfVar.b;
        bundle.putLong(RcsIntents.EXTRA_SIZE, j2);
        bundle.putLong(RcsIntents.EXTRA_PROGRESS, 0L);
        String str2 = dfhfVar.c;
        bundle.putString("rcs.intent.extra.contentType", str2);
        Optional optional = dfhfVar.e;
        if (optional.isPresent()) {
            bundle.putString(RcsIntents.EXTRA_USER_ID, (String) optional.get());
            dfda dfdaVarH = this.c.h((String) optional.get());
            if (!Objects.isNull(dfdaVarH)) {
                j = 0;
                bundle.putString(RcsIntents.EXTRA_PHONE_NUMBER, dfdaVarH.a);
                bundle.putLong(RcsIntents.EXTRA_CONTACT_ID, dfdaVarH.b);
                bundle.putBoolean(RcsIntents.EXTRA_IS_BLOCKED_USER, false);
            }
            dhja.c("FileTransferUtil.createCommonFileTransferExtras. EXTRA_USER_ID : %s EXTRA_SESSION_ID : %d EXTRA_FILENAME : %s EXTRA_SIZE : %d EXTRA_CONTENT_TYPE : %s", dhiz.USER_ID.c(optional), l2, dhiz.FILE.c(str), Long.valueOf(j2), str2);
            Optional optional2 = dfhfVar.m;
            optional2.ifPresent(new Consumer() { // from class: dfhg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i = dfhn.a;
                    bundle.putString(RcsIntents.EXTRA_PREVIEW_CONTENT_TYPE, (String) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            Optional optional3 = dfhfVar.n;
            optional3.ifPresent(new Consumer() { // from class: dfhh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i = dfhn.a;
                    bundle.putByteArray(RcsIntents.EXTRA_PREVIEW_DATA, (byte[]) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            dhja.c("FileTransferUtil.createCommonFileTransferExtras. EXTRA_PREVIEW_CONTENT_TYPE : %s, has EXTRA_PREVIEW_DATA: %b", optional2, Boolean.valueOf(optional3.isPresent()));
            l = (Long) dfhfVar.j.orElse(-1L);
            if (l.longValue() > j) {
                bundle.putLong(RcsIntents.EXTRA_ASSOCIATED_SESSION_ID, l.longValue());
                bundle.putBoolean(RcsIntents.EXTRA_IS_CONFERENCE, true);
                dhja.c("FileTransferUtil.createCommonFileTransferExtras. EXTRA_ASSOCIATED_SESSION_ID : %d EXTRA_IS_CONFERENCE : true", l);
            }
            dfhfVar.l.ifPresent(new Consumer() { // from class: dfhi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i = dfhn.a;
                    bundle.putString("rcs.intent.extra.uri", ((Uri) obj).toString());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            String str3 = dfhfVar.a;
            String str4 = (String) dfhfVar.f.orElse(null);
            basd.h(bundle, RcsIntents.EXTRA_MESSAGE_ID, basd.a(str3));
            bundle.putString(RcsIntents.EXTRA_REMOTE_INSTANCE, str4);
            if (((Boolean) b.a()).booleanValue()) {
                bundle.putString(RcsIntents.EXTRA_FALLBACK_URL, dfhfVar.d);
            } else {
                bundle.putString(RcsIntents.EXTRA_FALLBACK_URL, (String) dfhfVar.g.orElse(dfhfVar.d));
            }
            dfhfVar.h.ifPresent(new Consumer() { // from class: dfhj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i = dfhn.a;
                    bundle.putLong(RcsIntents.EXTRA_EXPIRY, ((Long) obj).longValue());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            dfhfVar.o.ifPresent(new Consumer() { // from class: dfhk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i = dfhn.a;
                    bundle.putByteArray(RcsIntents.EXTRA_RAW_FILE_TRANSFER_XML_BYTES, (byte[]) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            dhja.c("FileTransferUtil.createFileTransferExtras.EXTRA_MESSAGE_ID : %s EXTRA_REMOTE_INSTANCE : %s", str3, str4);
            return bundle;
        }
        j = 0;
        dhja.c("FileTransferUtil.createCommonFileTransferExtras. EXTRA_USER_ID : %s EXTRA_SESSION_ID : %d EXTRA_FILENAME : %s EXTRA_SIZE : %d EXTRA_CONTENT_TYPE : %s", dhiz.USER_ID.c(optional), l2, dhiz.FILE.c(str), Long.valueOf(j2), str2);
        Optional optional22 = dfhfVar.m;
        optional22.ifPresent(new Consumer() { // from class: dfhg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                int i = dfhn.a;
                bundle.putString(RcsIntents.EXTRA_PREVIEW_CONTENT_TYPE, (String) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        Optional optional32 = dfhfVar.n;
        optional32.ifPresent(new Consumer() { // from class: dfhh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                int i = dfhn.a;
                bundle.putByteArray(RcsIntents.EXTRA_PREVIEW_DATA, (byte[]) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        dhja.c("FileTransferUtil.createCommonFileTransferExtras. EXTRA_PREVIEW_CONTENT_TYPE : %s, has EXTRA_PREVIEW_DATA: %b", optional22, Boolean.valueOf(optional32.isPresent()));
        l = (Long) dfhfVar.j.orElse(-1L);
        if (l.longValue() > j) {
        }
        dfhfVar.l.ifPresent(new Consumer() { // from class: dfhi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                int i = dfhn.a;
                bundle.putString("rcs.intent.extra.uri", ((Uri) obj).toString());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        String str32 = dfhfVar.a;
        String str42 = (String) dfhfVar.f.orElse(null);
        basd.h(bundle, RcsIntents.EXTRA_MESSAGE_ID, basd.a(str32));
        bundle.putString(RcsIntents.EXTRA_REMOTE_INSTANCE, str42);
        if (((Boolean) b.a()).booleanValue()) {
        }
        dfhfVar.h.ifPresent(new Consumer() { // from class: dfhj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                int i = dfhn.a;
                bundle.putLong(RcsIntents.EXTRA_EXPIRY, ((Long) obj).longValue());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        dfhfVar.o.ifPresent(new Consumer() { // from class: dfhk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                int i = dfhn.a;
                bundle.putByteArray(RcsIntents.EXTRA_RAW_FILE_TRANSFER_XML_BYTES, (byte[]) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        dhja.c("FileTransferUtil.createFileTransferExtras.EXTRA_MESSAGE_ID : %s EXTRA_REMOTE_INSTANCE : %s", str32, str42);
        return bundle;
    }
}
