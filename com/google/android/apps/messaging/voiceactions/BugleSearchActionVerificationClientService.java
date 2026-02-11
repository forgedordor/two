package com.google.android.apps.messaging.voiceactions;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.ajso;
import defpackage.auvw;
import defpackage.barn;
import defpackage.cqtf;
import defpackage.daoz;
import defpackage.dapa;
import defpackage.efre;
import defpackage.eksl;
import defpackage.eksp;
import defpackage.fcsu;
import defpackage.fcyi;
import defpackage.fdbq;
import defpackage.fdjz;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class BugleSearchActionVerificationClientService extends efre {
    private static final eksp c = eksp.c("BugleConversation");
    private boolean d = false;
    private boolean e = true;
    private boolean f = false;
    private boolean g = false;

    /* compiled from: PG */
    public interface a {
        dapa dg();

        fcsu gi();

        void iI();

        void iK();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(a aVar, Intent intent, int i, ConversationId conversationId, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        dapa dapaVarDg = aVar.dg();
        try {
            auvw.c(dapaVarDg.a, fcyi.a, fdjz.a, new daoz(dapaVarDg, i, intent, conversationId, str, z, z2, z3, z4, null)).get(10L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            ((eksl) ((eksl) ((eksl) c.j()).g(e)).h("com/google/android/apps/messaging/voiceactions/BugleSearchActionVerificationClientService", "handleIntent", 189, "BugleSearchActionVerificationClientService.java")).r("Blocked for more than %d seconds waiting for the voice action handler to complete.", 10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[PHI: r9
      0x0082: PHI (r9v3 boolean) = (r9v2 boolean), (r9v4 boolean) binds: [B:33:0x007b, B:36:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089 A[PHI: r13
      0x0089: PHI (r13v2 boolean) = (r13v1 boolean), (r13v3 boolean) binds: [B:37:0x0082, B:40:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    @Override // defpackage.efre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Intent intent, boolean z) {
        String action;
        int i;
        ConversationId conversationId;
        boolean z2;
        if (!z) {
            throw new IllegalArgumentException("Can't perform action. isVerified is false");
        }
        a aVar = (a) cqtf.a(a.class);
        aVar.iK();
        if (intent == null || (action = intent.getAction()) == null || !fdbq.f(action, "com.google.android.voicesearch.SEND_MESSAGE_TO_CONTACTS")) {
            throw new IllegalArgumentException("Invalid action.");
        }
        Intent intent2 = new Intent(intent);
        String stringExtra = intent2.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (stringExtra == null || stringExtra.length() <= 0 || !fdbq.f(stringExtra, "android-app://com.google.android.googlequicksearchbox/https/www.google.com")) {
            throw new IllegalArgumentException("Invalid referer.");
        }
        boolean zHasExtra = intent.hasExtra("android.intent.extra.TEXT");
        boolean zHasExtra2 = intent.hasExtra("com.google.android.voicesearch.extra.RECIPIENT_CONVERSATION_ID");
        boolean zHasExtra3 = intent.hasExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID");
        boolean z3 = zHasExtra2 || zHasExtra3;
        if (zHasExtra && zHasExtra3 && intent.hasExtra("com.google.android.voicesearch.extra.SIM_ID")) {
            i = 2;
        } else if (!zHasExtra) {
            boolean zHasExtra4 = intent.hasExtra("com.google.android.voicesearch.extra.RECIPIENT_LIST");
            boolean zHasExtra5 = intent.hasExtra("com.google.android.voicesearch.extra.GROUP_NAME");
            if (zHasExtra) {
                if (zHasExtra4) {
                    i = 3;
                } else {
                    zHasExtra4 = false;
                    if (!zHasExtra) {
                    }
                }
            } else if (!zHasExtra) {
                boolean zHasExtra6 = intent.hasExtra("android.intent.extra.STREAM");
                if (zHasExtra && zHasExtra6 && z3) {
                    i = 5;
                } else if (zHasExtra && zHasExtra6) {
                    i = 6;
                    if (!zHasExtra4 && !zHasExtra5) {
                    }
                } else {
                    i = 7;
                }
            } else if (zHasExtra5) {
                i = 4;
            } else {
                zHasExtra5 = false;
                boolean zHasExtra62 = intent.hasExtra("android.intent.extra.STREAM");
                if (zHasExtra) {
                    if (zHasExtra) {
                        i = 7;
                    }
                }
            }
        } else if (z3) {
            i = 1;
        } else {
            z3 = false;
            boolean zHasExtra42 = intent.hasExtra("com.google.android.voicesearch.extra.RECIPIENT_LIST");
            boolean zHasExtra52 = intent.hasExtra("com.google.android.voicesearch.extra.GROUP_NAME");
            if (zHasExtra) {
            }
        }
        aVar.iI();
        String stringExtra2 = intent2.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID");
        ConversationId conversationIdA = ((ajso) aVar.gi().b()).a(intent2);
        if (conversationIdA == null) {
            ((eksl) ((eksl) c.h()).h("com/google/android/apps/messaging/voiceactions/BugleSearchActionVerificationClientService", "performAction", 109, "BugleSearchActionVerificationClientService.java")).q("Did not find MAPI ConversationId in intent.");
            ConversationIdType conversationIdTypeB = barn.b(intent2.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONVERSATION_ID"));
            if (conversationIdTypeB.b()) {
                conversationId = null;
            } else {
                conversationIdA = new BugleConversationId(conversationIdTypeB);
                conversationId = conversationIdA;
            }
        } else {
            conversationId = conversationIdA;
        }
        if (TextUtils.isEmpty(stringExtra2) && conversationId == null) {
            throw new IllegalArgumentException("Invalid recipient.");
        }
        if (intent2.hasExtra("EXPECT_EXTERNAL_APP_UI")) {
            this.d = intent2.getBooleanExtra("EXPECT_EXTERNAL_APP_UI", true);
        }
        if (intent2.hasExtra("EXPECT_EXTERNAL_CONFIRMATION")) {
            this.e = intent2.getBooleanExtra("EXPECT_EXTERNAL_CONFIRMATION", true);
        }
        if (intent2.hasExtra("android.intent.extra.STREAM")) {
            this.f = true;
        }
        if (intent2.hasExtra("FOCUS_ON_FIELD") && "message.text".equals(intent2.getStringExtra("FOCUS_ON_FIELD"))) {
            this.g = true;
        }
        Intent intent3 = new Intent(intent);
        intent3.replaceExtras((Bundle) null);
        if (intent.hasExtra("android.intent.extra.SUBJECT")) {
            intent3.putExtra("android.intent.extra.SUBJECT", intent.getStringExtra("android.intent.extra.SUBJECT"));
        }
        if (intent.hasExtra("extra_subject_mandatory")) {
            z2 = false;
            intent3.putExtra("extra_subject_mandatory", intent.getBooleanExtra("extra_subject_mandatory", false));
        } else {
            z2 = false;
        }
        if (intent.hasExtra("android.intent.extra.STREAM")) {
            if (intent.hasExtra("SEND_MULTIPLE") && intent.getBooleanExtra("SEND_MULTIPLE", z2)) {
                intent3.putParcelableArrayListExtra("android.intent.extra.STREAM", intent.getParcelableArrayListExtra("android.intent.extra.STREAM"));
            } else {
                intent3.putExtra("android.intent.extra.STREAM", intent.getParcelableExtra("android.intent.extra.STREAM"));
            }
        }
        if (intent.hasExtra("sms_body")) {
            intent3.putExtra("sms_body", intent.getStringExtra("sms_body"));
        }
        if (intent.hasExtra("android.intent.extra.TEXT")) {
            intent3.putExtra("android.intent.extra.TEXT", intent.getStringExtra("android.intent.extra.TEXT"));
        }
        if (intent.hasExtra("SEND_MULTIPLE")) {
            intent3.putExtra("SEND_MULTIPLE", intent.getBooleanExtra("SEND_MULTIPLE", false));
        }
        if (intent.hasExtra("FOCUS_ON_FIELD")) {
            intent3.putExtra("FOCUS_ON_FIELD", intent.getStringExtra("FOCUS_ON_FIELD"));
        }
        b(aVar, intent3, i, conversationId, stringExtra2, this.d, this.e, this.f, this.g);
    }
}
