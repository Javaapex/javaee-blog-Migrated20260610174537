import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://127.0.0.1:54026';

test('UI route / loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('Login with admin role', async ({ page }) => {
});
test('Logout', async ({ page }) => {
});
test('Signup', async ({ page }) => {
});
test('Protected route with admin role', async ({ page }) => {
});
test('Business logic: Create article', async ({ page }) => {
});
