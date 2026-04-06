package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController;
import d9.q;
import e9.i0;
import e9.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnimationInfo extends SpecialEffectsInfo {
        private FragmentAnim.AnimationOrAnimator animation;
        private boolean isAnimLoaded;
        private final boolean isPop;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnimationInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean z10) {
            super(operation, signal);
            s.g(operation, "operation");
            s.g(signal, "signal");
            this.isPop = z10;
        }

        public final FragmentAnim.AnimationOrAnimator getAnimation(Context context) {
            s.g(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            FragmentAnim.AnimationOrAnimator animationOrAnimatorLoadAnimation = FragmentAnim.loadAnimation(context, getOperation().getFragment(), getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE, this.isPop);
            this.animation = animationOrAnimatorLoadAnimation;
            this.isAnimLoaded = true;
            return animationOrAnimatorLoadAnimation;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class SpecialEffectsInfo {
        private final SpecialEffectsController.Operation operation;
        private final CancellationSignal signal;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation, CancellationSignal signal) {
            s.g(operation, "operation");
            s.g(signal, "signal");
            this.operation = operation;
            this.signal = signal;
        }

        public final void completeSpecialEffect() {
            this.operation.completeSpecialEffect(this.signal);
        }

        public final SpecialEffectsController.Operation getOperation() {
            return this.operation;
        }

        public final CancellationSignal getSignal() {
            return this.signal;
        }

        public final boolean isVisibilityUnchanged() {
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.Companion;
            View view = this.operation.getFragment().mView;
            s.f(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State stateAsOperationState = companion.asOperationState(view);
            SpecialEffectsController.Operation.State finalState = this.operation.getFinalState();
            if (stateAsOperationState == finalState) {
                return true;
            }
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateAsOperationState == state || finalState == state) ? false : true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ Collection<String> $names;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Collection<String> collection) {
            super(1);
            this.$names = collection;
        }

        @Override // s9.c
        public final Boolean invoke(Map.Entry<String, View> entry) {
            s.g(entry, "entry");
            return Boolean.valueOf(m0.z(this.$names, ViewCompat.getTransitionName(entry.getValue())));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 implements Animation.AnimationListener {
        final /* synthetic */ AnimationInfo $animationInfo;
        final /* synthetic */ SpecialEffectsController.Operation $operation;
        final /* synthetic */ View $viewToAnimate;
        final /* synthetic */ DefaultSpecialEffectsController this$0;

        public AnonymousClass3(SpecialEffectsController.Operation operation, DefaultSpecialEffectsController defaultSpecialEffectsController, View view, AnimationInfo animationInfo) {
            this.$operation = operation;
            this.this$0 = defaultSpecialEffectsController;
            this.$viewToAnimate = view;
            this.$animationInfo = animationInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAnimationEnd$lambda$0(DefaultSpecialEffectsController this$0, View view, AnimationInfo animationInfo) {
            s.g(this$0, "this$0");
            s.g(animationInfo, "$animationInfo");
            this$0.getContainer().endViewTransition(view);
            animationInfo.completeSpecialEffect();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            s.g(animation, "animation");
            this.this$0.getContainer().post(new d(this.this$0, this.$viewToAnimate, this.$animationInfo, 0));
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "Animation from operation " + this.$operation + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            s.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            s.g(animation, "animation");
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "Animation from operation " + this.$operation + " has reached onAnimationStart.");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup container) {
        super(container);
        s.g(container, "container");
    }

    private final void applyContainerChanges(SpecialEffectsController.Operation operation) {
        View view = operation.getFragment().mView;
        SpecialEffectsController.Operation.State finalState = operation.getFinalState();
        s.f(view, "view");
        finalState.applyState(view);
    }

    private final void captureTransitioningViews(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (ViewGroupCompat.isTransitionGroup(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                captureTransitioningViews(arrayList, childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeOperations$lambda$2(List awaitingContainerChanges, SpecialEffectsController.Operation operation, DefaultSpecialEffectsController this$0) {
        s.g(awaitingContainerChanges, "$awaitingContainerChanges");
        s.g(operation, "$operation");
        s.g(this$0, "this$0");
        if (awaitingContainerChanges.contains(operation)) {
            awaitingContainerChanges.remove(operation);
            this$0.applyContainerChanges(operation);
        }
    }

    private final void findNamedViews(Map<String, View> map, View view) {
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    findNamedViews(map, childAt);
                }
            }
        }
    }

    private final void retainMatchingViews(ArrayMap<String, View> arrayMap, Collection<String> collection) {
        Set<Map.Entry<String, View>> entries = arrayMap.entrySet();
        s.f(entries, "entries");
        i0.t(entries, new AnonymousClass1(collection), false);
    }

    private final void startAnimations(List<AnimationInfo> list, List<SpecialEffectsController.Operation> list2, boolean z10, Map<SpecialEffectsController.Operation, Boolean> map) {
        Context context = getContainer().getContext();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z11 = false;
        for (final AnimationInfo animationInfo : list) {
            if (animationInfo.isVisibilityUnchanged()) {
                animationInfo.completeSpecialEffect();
            } else {
                s.f(context, "context");
                FragmentAnim.AnimationOrAnimator animation = animationInfo.getAnimation(context);
                if (animation == null) {
                    animationInfo.completeSpecialEffect();
                } else {
                    final Animator animator = animation.animator;
                    if (animator == null) {
                        arrayList.add(animationInfo);
                    } else {
                        final SpecialEffectsController.Operation operation = animationInfo.getOperation();
                        Fragment fragment = operation.getFragment();
                        if (s.b(map.get(operation), Boolean.TRUE)) {
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                            }
                            animationInfo.completeSpecialEffect();
                        } else {
                            final boolean z12 = operation.getFinalState() == SpecialEffectsController.Operation.State.GONE;
                            if (z12) {
                                list2.remove(operation);
                            }
                            final View view = fragment.mView;
                            getContainer().startViewTransition(view);
                            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.startAnimations.1
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator anim) {
                                    s.g(anim, "anim");
                                    DefaultSpecialEffectsController.this.getContainer().endViewTransition(view);
                                    if (z12) {
                                        SpecialEffectsController.Operation.State finalState = operation.getFinalState();
                                        View viewToAnimate = view;
                                        s.f(viewToAnimate, "viewToAnimate");
                                        finalState.applyState(viewToAnimate);
                                    }
                                    animationInfo.completeSpecialEffect();
                                    if (FragmentManager.isLoggingEnabled(2)) {
                                        Log.v(FragmentManager.TAG, "Animator from operation " + operation + " has ended.");
                                    }
                                }
                            });
                            animator.setTarget(view);
                            animator.start();
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Animator from operation " + operation + " has started.");
                            }
                            animationInfo.getSignal().setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.a
                                @Override // androidx.core.os.CancellationSignal.OnCancelListener
                                public final void onCancel() {
                                    DefaultSpecialEffectsController.startAnimations$lambda$3(animator, operation);
                                }
                            });
                            z11 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            final AnimationInfo animationInfo2 = (AnimationInfo) obj;
            final SpecialEffectsController.Operation operation2 = animationInfo2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (z10) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
                }
                animationInfo2.completeSpecialEffect();
            } else if (z11) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
                animationInfo2.completeSpecialEffect();
            } else {
                final View view2 = fragment2.mView;
                s.f(context, "context");
                FragmentAnim.AnimationOrAnimator animation2 = animationInfo2.getAnimation(context);
                if (animation2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation3 = animation2.animation;
                if (animation3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (operation2.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
                    view2.startAnimation(animation3);
                    animationInfo2.completeSpecialEffect();
                } else {
                    getContainer().startViewTransition(view2);
                    FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation3, getContainer(), view2);
                    endViewTransitionAnimation.setAnimationListener(new AnonymousClass3(operation2, this, view2, animationInfo2));
                    view2.startAnimation(endViewTransitionAnimation);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "Animation from operation " + operation2 + " has started.");
                    }
                }
                animationInfo2.getSignal().setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.b
                    @Override // androidx.core.os.CancellationSignal.OnCancelListener
                    public final void onCancel() {
                        DefaultSpecialEffectsController.startAnimations$lambda$4(view2, this, animationInfo2, operation2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimations$lambda$3(Animator animator, SpecialEffectsController.Operation operation) {
        s.g(operation, "$operation");
        animator.end();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animator from operation " + operation + " has been canceled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimations$lambda$4(View view, DefaultSpecialEffectsController this$0, AnimationInfo animationInfo, SpecialEffectsController.Operation operation) {
        s.g(this$0, "this$0");
        s.g(animationInfo, "$animationInfo");
        s.g(operation, "$operation");
        view.clearAnimation();
        this$0.getContainer().endViewTransition(view);
        animationInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animation from operation " + operation + " has been cancelled.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.DefaultSpecialEffectsController, androidx.fragment.app.SpecialEffectsController] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.DefaultSpecialEffectsController] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v40, types: [androidx.core.app.SharedElementCallback] */
    private final Map<SpecialEffectsController.Operation, Boolean> startTransitions(List<TransitionInfo> list, List<SpecialEffectsController.Operation> list2, boolean z10, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        String str;
        Object obj;
        ArrayList<View> arrayList;
        String str2;
        Object obj2;
        Object obj3;
        String str3;
        View view;
        ArrayList<View> arrayList2;
        Object obj4;
        Object obj5;
        boolean z11;
        View view2;
        LinkedHashMap linkedHashMap;
        SpecialEffectsController.Operation operation3;
        ArrayMap arrayMap;
        LinkedHashMap linkedHashMap2;
        View view3;
        ArrayList<View> arrayList3;
        int i10;
        View view4;
        Rect rect;
        View view5;
        int i11;
        int i12;
        ?? r02 = this;
        SpecialEffectsController.Operation operation4 = operation;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj6 : list) {
            if (!((TransitionInfo) obj6).isVisibilityUnchanged()) {
                arrayList4.add(obj6);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList4.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj7 = arrayList4.get(i13);
            i13++;
            if (((TransitionInfo) obj7).getHandlingImpl() != null) {
                arrayList5.add(obj7);
            }
        }
        int size2 = arrayList5.size();
        FragmentTransitionImpl fragmentTransitionImpl = null;
        int i14 = 0;
        while (i14 < size2) {
            Object obj8 = arrayList5.get(i14);
            i14++;
            TransitionInfo transitionInfo = (TransitionInfo) obj8;
            FragmentTransitionImpl handlingImpl = transitionInfo.getHandlingImpl();
            if (fragmentTransitionImpl != null && handlingImpl != fragmentTransitionImpl) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.getOperation().getFragment() + " returned Transition " + transitionInfo.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            fragmentTransitionImpl = handlingImpl;
        }
        if (fragmentTransitionImpl == null) {
            for (TransitionInfo transitionInfo2 : list) {
                linkedHashMap3.put(transitionInfo2.getOperation(), Boolean.FALSE);
                transitionInfo2.completeSpecialEffect();
            }
        } else {
            View view6 = new View(r02.getContainer().getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList6 = new ArrayList<>();
            ArrayList<View> arrayList7 = new ArrayList<>();
            ArrayMap arrayMap2 = new ArrayMap();
            Iterator<TransitionInfo> it = list.iterator();
            Object obj9 = null;
            View view7 = null;
            boolean z12 = false;
            while (true) {
                boolean zHasNext = it.hasNext();
                str = FragmentManager.TAG;
                obj = obj9;
                if (!zHasNext) {
                    break;
                }
                TransitionInfo next = it.next();
                if (!next.hasSharedElementTransition() || operation4 == null || operation2 == null) {
                    arrayMap = arrayMap2;
                    linkedHashMap2 = linkedHashMap3;
                    view3 = view6;
                    rect2 = rect2;
                    arrayList6 = arrayList6;
                    obj9 = obj;
                    view7 = view7;
                    arrayList7 = arrayList7;
                    view6 = view3;
                    linkedHashMap3 = linkedHashMap2;
                    arrayMap2 = arrayMap;
                } else {
                    Object objWrapTransitionInSet = fragmentTransitionImpl.wrapTransitionInSet(fragmentTransitionImpl.cloneTransition(next.getSharedElementTransition()));
                    ArrayList<String> sharedElementSourceNames = operation2.getFragment().getSharedElementSourceNames();
                    s.f(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = operation4.getFragment().getSharedElementSourceNames();
                    View view8 = view7;
                    s.f(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = operation4.getFragment().getSharedElementTargetNames();
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    s.f(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                    int size3 = sharedElementTargetNames.size();
                    View view9 = view6;
                    Rect rect3 = rect2;
                    int i15 = 0;
                    while (i15 < size3) {
                        int i16 = size3;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i15));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i15));
                        }
                        i15++;
                        size3 = i16;
                    }
                    ArrayList<String> sharedElementTargetNames2 = operation2.getFragment().getSharedElementTargetNames();
                    s.f(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    q qVar = !z10 ? new q(operation4.getFragment().getExitTransitionCallback(), operation2.getFragment().getEnterTransitionCallback()) : new q(operation4.getFragment().getEnterTransitionCallback(), operation2.getFragment().getExitTransitionCallback());
                    SharedElementCallback sharedElementCallback = (SharedElementCallback) qVar.f1832j;
                    ?? r13 = (SharedElementCallback) qVar.k;
                    int i17 = 0;
                    for (int size4 = sharedElementSourceNames.size(); i17 < size4; size4 = size4) {
                        arrayMap2.put(sharedElementSourceNames.get(i17), sharedElementTargetNames2.get(i17));
                        i17++;
                    }
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, ">>> entering view names <<<");
                        arrayList3 = arrayList7;
                        int i18 = 0;
                        for (int size5 = sharedElementTargetNames2.size(); i18 < size5; size5 = size5) {
                            String str4 = sharedElementTargetNames2.get(i18);
                            Log.v(FragmentManager.TAG, "Name: " + str4);
                            i18++;
                        }
                        Log.v(FragmentManager.TAG, ">>> exiting view names <<<");
                        int i19 = 0;
                        for (int size6 = sharedElementSourceNames.size(); i19 < size6; size6 = size6) {
                            String str5 = sharedElementSourceNames.get(i19);
                            Log.v(FragmentManager.TAG, "Name: " + str5);
                            i19++;
                        }
                    } else {
                        arrayList3 = arrayList7;
                    }
                    ArrayMap arrayMap3 = new ArrayMap();
                    View view10 = operation4.getFragment().mView;
                    s.f(view10, "firstOut.fragment.mView");
                    r02.findNamedViews(arrayMap3, view10);
                    arrayMap3.retainAll(sharedElementSourceNames);
                    if (sharedElementCallback != null) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Log.v(FragmentManager.TAG, "Executing exit callback for operation " + operation4);
                        }
                        sharedElementCallback.onMapSharedElements(sharedElementSourceNames, arrayMap3);
                        int size7 = sharedElementSourceNames.size() - 1;
                        if (size7 >= 0) {
                            while (true) {
                                int i20 = size7 - 1;
                                String str6 = sharedElementSourceNames.get(size7);
                                View view11 = (View) arrayMap3.get(str6);
                                if (view11 == null) {
                                    arrayMap2.remove(str6);
                                    i12 = i20;
                                } else {
                                    i12 = i20;
                                    if (!s.b(str6, ViewCompat.getTransitionName(view11))) {
                                        arrayMap2.put(ViewCompat.getTransitionName(view11), (String) arrayMap2.remove(str6));
                                    }
                                }
                                if (i12 < 0) {
                                    break;
                                }
                                size7 = i12;
                            }
                        }
                    } else {
                        arrayMap2.retainAll(arrayMap3.keySet());
                    }
                    ArrayMap arrayMap4 = new ArrayMap();
                    View view12 = operation2.getFragment().mView;
                    s.f(view12, "lastIn.fragment.mView");
                    r02.findNamedViews(arrayMap4, view12);
                    arrayMap4.retainAll(sharedElementTargetNames2);
                    arrayMap4.retainAll(arrayMap2.values());
                    if (r13 != 0) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Log.v(FragmentManager.TAG, "Executing enter callback for operation " + operation2);
                        }
                        r13.onMapSharedElements(sharedElementTargetNames2, arrayMap4);
                        int size8 = sharedElementTargetNames2.size() - 1;
                        if (size8 >= 0) {
                            while (true) {
                                int i21 = size8 - 1;
                                String name = sharedElementTargetNames2.get(size8);
                                View view13 = (View) arrayMap4.get(name);
                                if (view13 == null) {
                                    s.f(name, "name");
                                    String strFindKeyForValue = FragmentTransition.findKeyForValue(arrayMap2, name);
                                    if (strFindKeyForValue != null) {
                                        arrayMap2.remove(strFindKeyForValue);
                                    }
                                    i11 = i21;
                                } else {
                                    i11 = i21;
                                    if (!s.b(name, ViewCompat.getTransitionName(view13))) {
                                        s.f(name, "name");
                                        String strFindKeyForValue2 = FragmentTransition.findKeyForValue(arrayMap2, name);
                                        if (strFindKeyForValue2 != null) {
                                            arrayMap2.put(strFindKeyForValue2, ViewCompat.getTransitionName(view13));
                                        }
                                    }
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                size8 = i11;
                            }
                        }
                    } else {
                        FragmentTransition.retainValues(arrayMap2, arrayMap4);
                    }
                    Set setKeySet = arrayMap2.keySet();
                    s.f(setKeySet, "sharedElementNameMapping.keys");
                    r02.retainMatchingViews(arrayMap3, setKeySet);
                    Collection collectionValues = arrayMap2.values();
                    s.f(collectionValues, "sharedElementNameMapping.values");
                    r02.retainMatchingViews(arrayMap4, collectionValues);
                    if (arrayMap2.isEmpty()) {
                        arrayList6.clear();
                        arrayList3.clear();
                        view7 = view8;
                        linkedHashMap3 = linkedHashMap4;
                        view6 = view9;
                        rect2 = rect3;
                        arrayList7 = arrayList3;
                        obj9 = null;
                    } else {
                        FragmentTransition.callSharedElementStartEnd(operation2.getFragment(), operation4.getFragment(), z10, arrayMap3, true);
                        OneShotPreDrawListener.add(r02.getContainer(), new c(operation2, operation4, z10, arrayMap4));
                        arrayList6.addAll(arrayMap3.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            i10 = 0;
                            view4 = view8;
                        } else {
                            i10 = 0;
                            view4 = (View) arrayMap3.get(sharedElementSourceNames.get(0));
                            fragmentTransitionImpl.setEpicenter(objWrapTransitionInSet, view4);
                        }
                        ArrayList<View> arrayList8 = arrayList3;
                        arrayList8.addAll(arrayMap4.values());
                        if (sharedElementTargetNames2.isEmpty() || (view5 = (View) arrayMap4.get(sharedElementTargetNames2.get(i10))) == null) {
                            rect = rect3;
                        } else {
                            rect = rect3;
                            OneShotPreDrawListener.add(r02.getContainer(), new d(fragmentTransitionImpl, view5, rect, 2));
                            z12 = true;
                        }
                        view3 = view9;
                        fragmentTransitionImpl.setSharedElementTargets(objWrapTransitionInSet, view3, arrayList6);
                        Rect rect4 = rect;
                        arrayMap = arrayMap2;
                        fragmentTransitionImpl.scheduleRemoveTargets(objWrapTransitionInSet, null, null, null, null, objWrapTransitionInSet, arrayList8);
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap2.put(operation4, bool);
                        linkedHashMap2.put(operation2, bool);
                        view7 = view4;
                        obj9 = objWrapTransitionInSet;
                        arrayList7 = arrayList8;
                        rect2 = rect4;
                        arrayList6 = arrayList6;
                        view6 = view3;
                        linkedHashMap3 = linkedHashMap2;
                        arrayMap2 = arrayMap;
                    }
                }
            }
            ArrayList<View> arrayList9 = arrayList6;
            ArrayMap arrayMap5 = arrayMap2;
            ArrayList<View> arrayList10 = arrayList7;
            View view14 = view7;
            boolean z13 = true;
            LinkedHashMap linkedHashMap5 = linkedHashMap3;
            View view15 = view6;
            Rect rect5 = rect2;
            ArrayList arrayList11 = new ArrayList();
            Iterator<TransitionInfo> it2 = list.iterator();
            Object objMergeTransitionsTogether = null;
            Object objMergeTransitionsTogether2 = null;
            while (it2.hasNext()) {
                TransitionInfo next2 = it2.next();
                if (next2.isVisibilityUnchanged()) {
                    linkedHashMap5.put(next2.getOperation(), Boolean.FALSE);
                    next2.completeSpecialEffect();
                } else {
                    Object objCloneTransition = fragmentTransitionImpl.cloneTransition(next2.getTransition());
                    SpecialEffectsController.Operation operation5 = next2.getOperation();
                    boolean z14 = (obj == null || !(operation5 == operation4 || operation5 == operation2)) ? false : z13;
                    if (objCloneTransition != null) {
                        Object obj10 = objMergeTransitionsTogether2;
                        ArrayList<View> arrayList12 = new ArrayList<>();
                        View view16 = operation5.getFragment().mView;
                        Iterator<TransitionInfo> it3 = it2;
                        s.f(view16, "operation.fragment.mView");
                        r02.captureTransitioningViews(arrayList12, view16);
                        if (z14) {
                            if (operation5 == operation4) {
                                arrayList12.removeAll(m0.W(arrayList9));
                            } else {
                                arrayList12.removeAll(m0.W(arrayList10));
                            }
                        }
                        if (arrayList12.isEmpty()) {
                            fragmentTransitionImpl.addTarget(objCloneTransition, view15);
                            str3 = str;
                            obj3 = objMergeTransitionsTogether;
                            obj2 = objCloneTransition;
                            operation3 = operation5;
                            view = view14;
                            obj5 = obj10;
                            z11 = true;
                            view2 = view15;
                            arrayList2 = arrayList9;
                            linkedHashMap = linkedHashMap5;
                            obj4 = obj;
                        } else {
                            fragmentTransitionImpl.addTargets(objCloneTransition, arrayList12);
                            Object obj11 = objMergeTransitionsTogether;
                            obj2 = objCloneTransition;
                            obj3 = obj11;
                            str3 = str;
                            view = view14;
                            arrayList2 = arrayList9;
                            obj4 = obj;
                            obj5 = obj10;
                            z11 = true;
                            view2 = view15;
                            linkedHashMap = linkedHashMap5;
                            fragmentTransitionImpl.scheduleRemoveTargets(obj2, obj2, arrayList12, null, null, null, null);
                            if (operation5.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                                operation3 = operation5;
                                list2.remove(operation3);
                                ArrayList<View> arrayList13 = new ArrayList<>(arrayList12);
                                arrayList13.remove(operation3.getFragment().mView);
                                fragmentTransitionImpl.scheduleHideFragmentView(obj2, operation3.getFragment().mView, arrayList13);
                                OneShotPreDrawListener.add(getContainer(), new androidx.compose.material.ripple.a(arrayList12, 5));
                            } else {
                                operation3 = operation5;
                            }
                        }
                        if (operation3.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                            arrayList11.addAll(arrayList12);
                            if (z12) {
                                fragmentTransitionImpl.setEpicenter(obj2, rect5);
                            }
                        } else {
                            fragmentTransitionImpl.setEpicenter(obj2, view);
                        }
                        linkedHashMap.put(operation3, Boolean.TRUE);
                        if (next2.isOverlapAllowed()) {
                            objMergeTransitionsTogether = fragmentTransitionImpl.mergeTransitionsTogether(obj3, obj2, null);
                            it2 = it3;
                            objMergeTransitionsTogether2 = obj5;
                            linkedHashMap5 = linkedHashMap;
                            obj = obj4;
                            arrayList9 = arrayList2;
                            view15 = view2;
                            z13 = z11;
                            r02 = this;
                        } else {
                            objMergeTransitionsTogether2 = fragmentTransitionImpl.mergeTransitionsTogether(obj5, obj2, null);
                            r02 = this;
                            linkedHashMap5 = linkedHashMap;
                            objMergeTransitionsTogether = obj3;
                            obj = obj4;
                            arrayList9 = arrayList2;
                            view15 = view2;
                            z13 = z11;
                            it2 = it3;
                        }
                        view14 = view;
                        str = str3;
                    } else if (!z14) {
                        linkedHashMap5.put(operation5, Boolean.FALSE);
                        next2.completeSpecialEffect();
                    }
                }
            }
            String str7 = str;
            ArrayList<View> arrayList14 = arrayList9;
            linkedHashMap3 = linkedHashMap5;
            boolean z15 = z13;
            Object obj12 = obj;
            Object objMergeTransitionsInSequence = fragmentTransitionImpl.mergeTransitionsInSequence(objMergeTransitionsTogether, objMergeTransitionsTogether2, obj12);
            if (objMergeTransitionsInSequence != null) {
                ArrayList arrayList15 = new ArrayList();
                for (Object obj13 : list) {
                    if (!((TransitionInfo) obj13).isVisibilityUnchanged()) {
                        arrayList15.add(obj13);
                    }
                }
                int size9 = arrayList15.size();
                int i22 = 0;
                while (i22 < size9) {
                    Object obj14 = arrayList15.get(i22);
                    i22++;
                    TransitionInfo transitionInfo3 = (TransitionInfo) obj14;
                    Object transition = transitionInfo3.getTransition();
                    SpecialEffectsController.Operation operation6 = transitionInfo3.getOperation();
                    boolean z16 = (obj12 == null || !(operation6 == operation4 || operation6 == operation2)) ? false : z15;
                    if (transition == null && !z16) {
                        str2 = str7;
                    } else if (ViewCompat.isLaidOut(getContainer())) {
                        str2 = str7;
                        fragmentTransitionImpl.setListenerForTransitionEnd(transitionInfo3.getOperation().getFragment(), objMergeTransitionsInSequence, transitionInfo3.getSignal(), new i(transitionInfo3, operation6, 2));
                    } else {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            str2 = str7;
                            Log.v(str2, "SpecialEffectsController: Container " + getContainer() + " has not been laid out. Completing operation " + operation6);
                        } else {
                            str2 = str7;
                        }
                        transitionInfo3.completeSpecialEffect();
                    }
                    operation4 = operation;
                    str7 = str2;
                }
                String str8 = str7;
                if (ViewCompat.isLaidOut(getContainer())) {
                    FragmentTransition.setViewVisibility(arrayList11, 4);
                    ArrayList<String> arrayListPrepareSetNameOverridesReordered = fragmentTransitionImpl.prepareSetNameOverridesReordered(arrayList10);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(str8, ">>>>> Beginning transition <<<<<");
                        Log.v(str8, ">>>>> SharedElementFirstOutViews <<<<<");
                        int size10 = arrayList14.size();
                        int i23 = 0;
                        while (i23 < size10) {
                            View sharedElementFirstOutViews = arrayList14.get(i23);
                            i23++;
                            s.f(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                            View view17 = sharedElementFirstOutViews;
                            Log.v(str8, "View: " + view17 + " Name: " + ViewCompat.getTransitionName(view17));
                        }
                        arrayList = arrayList14;
                        Log.v(str8, ">>>>> SharedElementLastInViews <<<<<");
                        int size11 = arrayList10.size();
                        int i24 = 0;
                        while (i24 < size11) {
                            View sharedElementLastInViews = arrayList10.get(i24);
                            i24++;
                            s.f(sharedElementLastInViews, "sharedElementLastInViews");
                            View view18 = sharedElementLastInViews;
                            Log.v(str8, "View: " + view18 + " Name: " + ViewCompat.getTransitionName(view18));
                        }
                    } else {
                        arrayList = arrayList14;
                    }
                    fragmentTransitionImpl.beginDelayedTransition(getContainer(), objMergeTransitionsInSequence);
                    fragmentTransitionImpl.setNameOverridesReordered(getContainer(), arrayList, arrayList10, arrayListPrepareSetNameOverridesReordered, arrayMap5);
                    FragmentTransition.setViewVisibility(arrayList11, 0);
                    fragmentTransitionImpl.swapSharedElementTargets(obj12, arrayList, arrayList10);
                    return linkedHashMap3;
                }
            }
        }
        return linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTransitions$lambda$10(FragmentTransitionImpl impl, View view, Rect lastInEpicenterRect) {
        s.g(impl, "$impl");
        s.g(lastInEpicenterRect, "$lastInEpicenterRect");
        impl.getBoundsOnScreen(view, lastInEpicenterRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTransitions$lambda$11(ArrayList transitioningViews) {
        s.g(transitioningViews, "$transitioningViews");
        FragmentTransition.setViewVisibility(transitioningViews, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTransitions$lambda$14$lambda$13(TransitionInfo transitionInfo, SpecialEffectsController.Operation operation) {
        s.g(transitionInfo, "$transitionInfo");
        s.g(operation, "$operation");
        transitionInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Transition for operation " + operation + " has completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTransitions$lambda$9(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, ArrayMap lastInViews) {
        s.g(lastInViews, "$lastInViews");
        FragmentTransition.callSharedElementStartEnd(operation.getFragment(), operation2.getFragment(), z10, lastInViews, false);
    }

    private final void syncAnimations(List<? extends SpecialEffectsController.Operation> list) {
        Fragment fragment = ((SpecialEffectsController.Operation) m0.H(list)).getFragment();
        for (SpecialEffectsController.Operation operation : list) {
            operation.getFragment().mAnimationInfo.mEnterAnim = fragment.mAnimationInfo.mEnterAnim;
            operation.getFragment().mAnimationInfo.mExitAnim = fragment.mAnimationInfo.mExitAnim;
            operation.getFragment().mAnimationInfo.mPopEnterAnim = fragment.mAnimationInfo.mPopEnterAnim;
            operation.getFragment().mAnimationInfo.mPopExitAnim = fragment.mAnimationInfo.mPopExitAnim;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    @Override // androidx.fragment.app.SpecialEffectsController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void executeOperations(java.util.List<? extends androidx.fragment.app.SpecialEffectsController.Operation> r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController.executeOperations(java.util.List, boolean):void");
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class TransitionInfo extends SpecialEffectsInfo {
        private final boolean isOverlapAllowed;
        private final Object sharedElementTransition;
        private final Object transition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransitionInfo(SpecialEffectsController.Operation operation, CancellationSignal signal, boolean z10, boolean z11) {
            Object returnTransition;
            super(operation, signal);
            s.g(operation, "operation");
            s.g(signal, "signal");
            SpecialEffectsController.Operation.State finalState = operation.getFinalState();
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (finalState == state) {
                Fragment fragment = operation.getFragment();
                returnTransition = z10 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = operation.getFragment();
                returnTransition = z10 ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = returnTransition;
            this.isOverlapAllowed = operation.getFinalState() == state ? z10 ? operation.getFragment().getAllowReturnTransitionOverlap() : operation.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z11 ? z10 ? operation.getFragment().getSharedElementReturnTransition() : operation.getFragment().getSharedElementEnterTransition() : null;
        }

        public final FragmentTransitionImpl getHandlingImpl() {
            FragmentTransitionImpl handlingImpl = getHandlingImpl(this.transition);
            FragmentTransitionImpl handlingImpl2 = getHandlingImpl(this.sharedElementTransition);
            if (handlingImpl == null || handlingImpl2 == null || handlingImpl == handlingImpl2) {
                return handlingImpl == null ? handlingImpl2 : handlingImpl;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        public final Object getTransition() {
            return this.transition;
        }

        public final boolean hasSharedElementTransition() {
            return this.sharedElementTransition != null;
        }

        public final boolean isOverlapAllowed() {
            return this.isOverlapAllowed;
        }

        private final FragmentTransitionImpl getHandlingImpl(Object obj) {
            if (obj == null) {
                return null;
            }
            FragmentTransitionImpl fragmentTransitionImpl = FragmentTransition.PLATFORM_IMPL;
            if (fragmentTransitionImpl != null && fragmentTransitionImpl.canHandle(obj)) {
                return fragmentTransitionImpl;
            }
            FragmentTransitionImpl fragmentTransitionImpl2 = FragmentTransition.SUPPORT_IMPL;
            if (fragmentTransitionImpl2 != null && fragmentTransitionImpl2.canHandle(obj)) {
                return fragmentTransitionImpl2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }
    }
}
