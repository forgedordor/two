package com.google.android.apps.messaging.ui.conversation.toolstone;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.apps.messaging.R;
import defpackage.baeb;
import defpackage.cpdw;
import defpackage.cwuh;
import defpackage.fcsu;
import defpackage.fdbk;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ConversationToolstoneView extends cwuh {
    public fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConversationToolstoneView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onFinishInflate() {
        super.onFinishInflate();
        new cpdw(this, R.id.toolstone_stub, R.id.toolstone_inflated);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationToolstoneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        fcsu fcsuVar = this.a;
        if (fcsuVar == null) {
            fdbq.c("conversationMessageDataFactory");
            fcsuVar = null;
        }
        ((baeb) fcsuVar.b()).a();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 android.content.Context)
      (wrap:android.util.AttributeSet:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null android.util.AttributeSet) : (r2v0 android.util.AttributeSet))
     A[MD:(android.content.Context, android.util.AttributeSet):void (m)] (LINE:6) call: com.google.android.apps.messaging.ui.conversation.toolstone.ConversationToolstoneView.<init>(android.content.Context, android.util.AttributeSet):void type: THIS */
    public /* synthetic */ ConversationToolstoneView(Context context, AttributeSet attributeSet, int i, fdbk fdbkVar) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
