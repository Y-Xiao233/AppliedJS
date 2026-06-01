package net.yxiao233.appliedjs.kubejs.component.transform;

import appeng.recipes.transform.TransformCircumstance;
import net.yxiao233.appliedjs.utils.KubeUtil;

public class TransformRecipeWrapper {
    public static final TransformCircumstance EXPLOSION = TransformCircumstance.EXPLOSION;
    public static TransformCircumstance fluid(Object o){
        return TransformCircumstance.fluid(KubeUtil.getFluidTagFromObject(o));
    }
}
