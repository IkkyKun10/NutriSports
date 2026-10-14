package org.riezki.nutrisports.shared.component.dialog

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import org.jetbrains.compose.resources.painterResource
import org.riezki.nutrisports.shared.Alpha
import org.riezki.nutrisports.shared.FontSize
import org.riezki.nutrisports.shared.IconPrimary
import org.riezki.nutrisports.shared.Resources
import org.riezki.nutrisports.shared.Surface
import org.riezki.nutrisports.shared.TextPrimary
import org.riezki.nutrisports.shared.TextSecondary
import org.riezki.nutrisports.shared.domain.ProductCategory

/**
 * @author riezky maisyar
 */

@Composable
fun CategoriesDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    onConfirmClick: (ProductCategory) -> Unit,
    category: ProductCategory
) {
    var selectedCategory by remember(category) { mutableStateOf(category) }

    AlertDialog(
        containerColor = Surface,
        title = {
            Text(
                text = "Select a Category",
                fontSize = FontSize.EXTRA_MEDIUM,
                color = TextPrimary
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                ProductCategory.entries.fastForEach { currentCategory ->
                    val animatedBackground by animateColorAsState(
                        targetValue = if (currentCategory == selectedCategory) currentCategory.color.copy(
                            alpha = Alpha.TWENTY_PERCENT
                        ) else Color.Transparent
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(6.dp))
                            .background(animatedBackground)
                            .clickable { selectedCategory = currentCategory }
                            .padding(vertical = 16.dp, horizontal = 12.dp)
                    ) {
                        Text(
                            text = currentCategory.title,
                            modifier = Modifier.weight(1f),
                            color = TextPrimary,
                            fontSize = FontSize.REGULAR
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        AnimatedVisibility(
                            visible = selectedCategory == currentCategory
                        ) {
                            Icon(
                                modifier = Modifier.size(14.dp),
                                painter = painterResource(Resources.Icon.Checkmark),
                                contentDescription = "Checkmark icon",
                                tint = IconPrimary
                            )
                        }
                    }
                }
            }
        },
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = { onConfirmClick(selectedCategory) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextSecondary
                )
            ) {
                Text(
                    text = "Confirm",
                    fontSize = FontSize.REGULAR,
                    fontWeight = FontWeight.Medium
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextPrimary.copy(alpha = Alpha.HALF)
                )
            ) {
                Text(
                    text = "Cancel",
                    fontSize = FontSize.REGULAR,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    )
}